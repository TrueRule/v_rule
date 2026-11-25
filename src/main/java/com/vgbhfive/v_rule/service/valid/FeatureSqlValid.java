package com.vgbhfive.v_rule.service.valid;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.vgbhfive.v_rule.common.aop.Valid;
import com.vgbhfive.v_rule.common.enums.ElementTypes;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.entity.FeatureDetailEntity;
import com.vgbhfive.v_rule.entity.FeatureEntity;
import com.vgbhfive.v_rule.mapper.FeatureMapper;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author: vgbhfive
 * @date: 2026/8/5 22:36
 */
@Service
@Valid(type = ElementTypes.FEATURE_SQL)
public class FeatureSqlValid implements ValidService<FeatureEntity> {

    private static final Logger logger = LoggerFactory.getLogger(FeatureSqlValid.class);

    private static final Pattern SQL_PARAM_PATTERN = Pattern.compile("#\\{([^}]+)\\}");

    // SQL注入检测的正则表达式
    private static final List<Pattern> INJECTION_PATTERNS = Arrays.asList(
            Pattern.compile("(?i).*\\bor\\b.*=.*"),
            Pattern.compile("(?i).*\\band\\b.*=.*"),
            Pattern.compile("(?i).*\\bunion\\b.*\\bselect\\b.*"),
            Pattern.compile("(?i).*--.*"),
            Pattern.compile("(?i).*\\/\\*.*\\*\\/.*"),
            Pattern.compile("(?i).*#.*"),
            Pattern.compile("(?i).*\\bsleep\\b.*\\(.*"),
            Pattern.compile("(?i).*\\bbenchmark\\b.*\\(.*"),
            Pattern.compile(".*;\\s*drop\\b.*"),
            Pattern.compile(".*;\\s*delete\\b.*"),
            Pattern.compile(".*;\\s*update\\b.*"),
            Pattern.compile(".*;\\s*insert\\b.*"),
            Pattern.compile("(?i).*\\bexec\\b.*\\(.*"),
            Pattern.compile("(?i).*\\bexecute\\b.*\\(.*")
    );

    @Autowired
    private FeatureMapper featureMapper;

    @Override
    public void checkParams(FeatureEntity featureEntity, boolean isUpdate) {
        List<FeatureEntity> objectList = featureMapper.selectList(new QueryWrapper<FeatureEntity>().
                eq("line_no", featureEntity.getLineNo()).
                eq("feature_key", featureEntity.getFeatureKey()).
                eq("is_delete", 0));
        if (isUpdate) {
            for (FeatureEntity entity : objectList) {
                if (!featureEntity.getId().equals(entity.getId())) {
                    throw new ParamException("不允许特征字段相同:" + featureEntity.getFeatureKey());
                }
            }
        } else {
            // 新增
            if (Objects.nonNull(objectList) && !objectList.isEmpty()) {
                throw new ParamException("不允许特征字段相同:" + featureEntity.getFeatureKey());
            }
        }

        // 长度限制
        if (featureEntity.getSqlContext().length() >= 512) {
            throw new ParamException("特征 SQL 内容超出长度限制:" + featureEntity.getSqlContext().length());
        }

        // SQL预注入参数与依赖数据源是否一致检查
        if (!checkSqlAndDetail(featureEntity.getSqlContext(), featureEntity.getDetailEntityList())) {
            throw new ParamException("SQL参数与特征依赖字段检查异常！");
        }

        // SQL注入防护检查
        if (injectCheck(featureEntity.getSqlContext())) {
            throw new ParamException("SQL注入防护检查异常！");
        }
    }

    /**
     * SQL预注入参数与依赖数据源是否一致检查
     * @param sqlContext
     * @param detailEntityList
     * @return
     */
    private boolean checkSqlAndDetail(String sqlContext, List<FeatureDetailEntity> detailEntityList) {
        // 1. 提取 SQL 中所有的 #{key}
        Set<String> sqlKeys = new HashSet<>();
        if (StringUtils.isNoneBlank(sqlContext)) {
            Matcher matcher = SQL_PARAM_PATTERN.matcher(sqlContext);
            while (matcher.find()) {
                sqlKeys.add(matcher.group(1).trim());
            }
        }

        // 2. 提取 detailList 中所有的 param
        Set<String> listParamKeys = Optional.ofNullable(detailEntityList)
                .orElse(Collections.emptyList())
                .stream()
                .map(map -> map.getParam())
                .filter(Objects::nonNull)
                .map(String::trim)
                .collect(Collectors.toSet());

        // 3. 比较两个 Set 是否完全相同
        return sqlKeys.equals(listParamKeys);
    }

    /**
     * SQL 注入防护检查
     * @param sqlContext
     * @return
     */
    private boolean injectCheck(String sqlContext) {
        // SQL语句为空检查
        if (sqlContext == null || sqlContext.trim().isEmpty()) {
            return true;
        }

        // 多语句执行风险
        if (sqlContext.contains(";") && !sqlContext.trim().endsWith(";")) {
            logger.warn("SQL 特征不允许多语句同时执行！");
            return true;
        }

        // SQL语句类型检查
        if (!sqlContext.toUpperCase().matches("^\\s*(SELECT).*")) {
            logger.warn("SQL 特征仅允许SELECT 操作！");
            return true;
        }
        return false;
    }

    /**
     * 检查参数是否包含 SQL 注入
     * @param param 参数值
     * @return true=包含注入，false=安全
     */
    public static boolean checkParam(Object param) {
        if (param == null) {
            return false;
        }
        String paramStr;
        if (param instanceof String) {
            paramStr = (String) param;
        } else {
            paramStr = param.toString();
        }
        if (paramStr.trim().isEmpty()) {
            return false;
        }

        // 【检查1】使用正则表达式检测已知的注入模式
        for (Pattern pattern : INJECTION_PATTERNS) {
            if (pattern.matcher(paramStr).find()) {
                logger.warn("SQL 特征命中仿注入正则. pattern: {}", pattern.pattern());
                return true;
            }
        }

        // 【检查3】检测危险的字符组合
        String upperParam = paramStr.toUpperCase();
        if ((paramStr.contains("'") && upperParam.contains(" OR ")) ||
                (paramStr.contains("\"") && upperParam.contains(" OR ")) ||
                (paramStr.contains("'") && upperParam.contains(" AND ")) ||
                (upperParam.matches(".*\\d\\s*[=<>]+\\s*\\d.*"))) {
            logger.warn("SQL 特征包含危险的字符组合！");
            return true;
        }
        long singleQuotes = paramStr.chars().filter(c -> c == '\'').count();
        long doubleQuotes = paramStr.chars().filter(c -> c == '"').count();
        if (singleQuotes > 2 || doubleQuotes > 2) {
            return true;
        }

        // 【检查4】检测编码绕过
        if (paramStr.contains("\\u") || paramStr.contains("\\x") || paramStr.matches("(?i).*0x[0-9a-f]+.*")) {
            logger.warn("SQL 特征检查命中可能会被绕过！");
            return true;
        }
        return false;
    }

}
