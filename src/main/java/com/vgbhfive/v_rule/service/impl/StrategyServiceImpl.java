package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.config.AuditMetaObjectHandler;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.RuleType;
import com.vgbhfive.v_rule.common.exception.DataBaseException;
import com.vgbhfive.v_rule.common.exception.ParamException;
import com.vgbhfive.v_rule.common.utils.CompareUtil;
import com.vgbhfive.v_rule.common.utils.NoGenerateUtil;
import com.vgbhfive.v_rule.common.utils.RequestHolder;
import com.vgbhfive.v_rule.dto.PageResponse;
import com.vgbhfive.v_rule.dto.ResponseContent;
import com.vgbhfive.v_rule.dto.deploy.DetailCompareResult;
import com.vgbhfive.v_rule.dto.deploy.SceneStruct;
import com.vgbhfive.v_rule.dto.deploy.VersionDiffDetail;
import com.vgbhfive.v_rule.dto.strategy.StrategyListDto;
import com.vgbhfive.v_rule.dto.strategy.StrategyQueryParam;
import com.vgbhfive.v_rule.entity.StrategyEntity;
import com.vgbhfive.v_rule.entity.StrategyRuleDetailEntity;
import com.vgbhfive.v_rule.mapper.StrategyMapper;
import com.vgbhfive.v_rule.mapper.StrategyRuleDetailMapper;
import com.vgbhfive.v_rule.service.StrategyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/11/28 15:01
 */
@Service
public class StrategyServiceImpl implements StrategyService {

    @Autowired
    private StrategyMapper strategyMapper;
    @Autowired
    private StrategyRuleDetailMapper strategyRuleDetailMapper;
    @Autowired
    private AuditMetaObjectHandler auditMetaObjectHandler;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(StrategyQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<StrategyListDto> strategyListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                strategyMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                strategyMapper.queryTotalCount(param) : 0;

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<StrategyListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, strategyListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent create(StrategyEntity strategyEntity, boolean isUpdate) {
        if (isUpdate) {
            strategyEntity.setVersion(strategyEntity.getVersion() + 1);
        } else {
            strategyEntity.setStrategyNo(noGenerateUtil.generateNo(Constant.NO_CLJ));
            strategyEntity.setVersion(1);
        }
        strategyEntity.setId(null);
        strategyEntity.setIsDelete(0);

        List<StrategyRuleDetailEntity> ruleDetailEntityList = buildRuleDetailList(strategyEntity);
        ruleDetailEntityList.forEach(auditMetaObjectHandler::fillInsert);
        Integer insertDetail = strategyRuleDetailMapper.batchInsertDetails(ruleDetailEntityList);
        if (insertDetail != strategyEntity.getRuleDetailEntityList().size()) {
            throw new DataBaseException("创建策略集失败");
        }
        int insert = strategyMapper.insert(strategyEntity);
        if (insert < 1) {
            throw new DataBaseException("创建策略集失败");
        }
        return ResponseContent.success(String.format("%s策略集成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent detail(Integer id) {
        return ResponseContent.success(strategyMapper.queryDetailById(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent update(StrategyEntity strategyEntity) {
        if (Objects.isNull(strategyEntity.getVersion())) {
            throw new ParamException("版本号不能为空");
        }
        StrategyEntity current = strategyMapper.selectById(strategyEntity.getId());
        if (current == null || !Integer.valueOf(0).equals(current.getIsDelete())) {
            throw new DataBaseException("更新策略集失败");
        }
        if (!Objects.equals(current.getVersion(), strategyEntity.getVersion())) {
            throw new ParamException("数据已被修改，请刷新后重试");
        }
        StrategyEntity oldStrategyEntity = new StrategyEntity();
        oldStrategyEntity.setIsDelete(1);
        int update = strategyMapper.update(oldStrategyEntity,
                new UpdateWrapper<StrategyEntity>().eq("id", strategyEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("更新策略集失败");
        }
        StrategyRuleDetailEntity oldStrategyRuleDetailEntity = new StrategyRuleDetailEntity();
        oldStrategyRuleDetailEntity.setIsDelete(1);
        strategyRuleDetailMapper.update(oldStrategyRuleDetailEntity,
                new UpdateWrapper<StrategyRuleDetailEntity>().eq("strategy_no", strategyEntity.getStrategyNo()).eq("is_delete", 0));
        return this.create(strategyEntity, true);
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        StrategyEntity oldStrategyEntity = new StrategyEntity();
        oldStrategyEntity.setIsValid(status);
        int update = strategyMapper.update(oldStrategyEntity,
                new UpdateWrapper<StrategyEntity>().eq("id", id));
        if (update < 1) {
            throw new DataBaseException("更新规则集状态失败");
        }
        return ResponseContent.success("更新规则集状态成功");
    }

    private List<StrategyRuleDetailEntity> buildRuleDetailList(StrategyEntity strategyEntity) {
        List<StrategyRuleDetailEntity> ruleDetailEntityList = new ArrayList<>();
        strategyEntity.getRuleDetailEntityList().forEach(detailEntity -> {
            detailEntity.setId(null);
            detailEntity.setStrategyNo(strategyEntity.getStrategyNo());
            detailEntity.setVersion(strategyEntity.getVersion());
            detailEntity.setIsDelete(0);
            ruleDetailEntityList.add(detailEntity);
        });
        return ruleDetailEntityList;
    }

    @Override
    public List<SceneStruct.Strategy> queryStrategyByStrategyNos(Set<String> strategyNoSet, String type) {
        List<SceneStruct.Strategy> strategyList = strategyMapper.queryStrategyByStrategyNos(strategyNoSet);
        strategyList.forEach(strategy -> {
            strategy.setType(type);
            strategy.setRuleNoList(strategyMapper.queryStrategyDetailRuleNoByStrategyNo(strategy.getNo(), RuleType.RULE.getKey()));
            strategy.setRuleSetNoList(strategyMapper.queryStrategyDetailRuleNoByStrategyNo(strategy.getNo(), RuleType.RULE_SET.getKey()));
            strategy.setRuleTreeNoList(strategyMapper.queryStrategyDetailRuleNoByStrategyNo(strategy.getNo(), RuleType.RULE_TREE.getKey()));
            strategy.setStrategyDetailList(strategyRuleDetailMapper.queryStrategyDetailByStrategyNo(strategy.getNo()));
        });
        return strategyList;
    }

    @Override
    public List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.Strategy> strategyList, List<SceneStruct.Strategy> lastStrategyList) throws Exception {
        List<VersionDiffDetail> versionDiffDetailList = new ArrayList<>();
        Map<String, SceneStruct.Strategy> lastStrategyMap = new HashMap<>();
        lastStrategyList.forEach(strategy -> lastStrategyMap.put(strategy.getNo(), strategy));

        List<String> ignoreList = new ArrayList<>();
        ignoreList.add("ruleNoList");
        ignoreList.add("ruleSetNoList");
        ignoreList.add("productNoList");
        ignoreList.add("version");
        ignoreList.add("isValid");
        for (SceneStruct.Strategy strategy : strategyList) {
            List<DetailCompareResult> detailCompareResultList;
            if (lastStrategyMap.containsKey(strategy.getNo())) {
                SceneStruct.Strategy lastStrategy = lastStrategyMap.get(strategy.getNo());
                detailCompareResultList = CompareUtil.compare(lastStrategy, strategy, ignoreList);
                lastStrategyList.remove(lastStrategy);
            } else {
                detailCompareResultList = CompareUtil.compare(null, strategy, ignoreList);
            }
            if (!detailCompareResultList.isEmpty()) {
                versionDiffDetailList.add(new VersionDiffDetail(strategy.getNo(), strategy.getName(), detailCompareResultList));
            }
        }

        for (SceneStruct.Strategy lastStrategy : lastStrategyList) {
            List<DetailCompareResult> detailCompareResultList = CompareUtil.compare(lastStrategy, null, ignoreList);
            versionDiffDetailList.add(new VersionDiffDetail(lastStrategy.getNo(), lastStrategy.getName(), detailCompareResultList));
        }
        return versionDiffDetailList;
    }

    @Override
    public ResponseContent updateStrategyDeployTime(List<SceneStruct.Strategy> strategyList, Date deployTime) {
        StrategyEntity auditEntity = new StrategyEntity();
        auditMetaObjectHandler.fillUpdate(auditEntity);
        Integer update = strategyMapper.updateDeployTimeBatch(strategyList, deployTime, auditEntity);
        if (update != strategyList.size()) {
            throw new DataBaseException("更新策略集上线时间失败");
        }
        return ResponseContent.success();
    }

    @Override
    public ResponseContent dropdownList(StrategyQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        return ResponseContent.success(strategyMapper.selectDropdownList(param.getLineNo(), lineList));
    }

}
