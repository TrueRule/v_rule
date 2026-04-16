package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.constants.Constant;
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
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeListDto;
import com.vgbhfive.v_rule.dto.ruleTree.RuleTreeQueryParam;
import com.vgbhfive.v_rule.entity.RuleTreeDetailEntity;
import com.vgbhfive.v_rule.entity.RuleTreeEntity;
import com.vgbhfive.v_rule.mapper.RuleTreeDetailMapper;
import com.vgbhfive.v_rule.mapper.RuleTreeMapper;
import com.vgbhfive.v_rule.service.RuleTreeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/4/9 16:26
 */
@Service
public class RuleTreeServiceImpl implements RuleTreeService {

    @Autowired
    private RuleTreeMapper ruleTreeMapper;
    @Autowired
    private RuleTreeDetailMapper ruleTreeDetailMapper;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(RuleTreeQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<RuleTreeListDto> ruleTreeListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                ruleTreeMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ? ruleTreeMapper.queryTotalCount(param) : 0;

        int totalPage = (totalCount - 1) / limit + 1;
        PageResponse<RuleTreeListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, ruleTreeListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    public ResponseContent create(RuleTreeEntity ruleTreeEntity, boolean isUpdate) {
        Date now = new Date();
        if (isUpdate) {
            ruleTreeEntity.setVersion(ruleTreeEntity.getVersion() + 1);
        } else {
            ruleTreeEntity.setRuleTreeNo(noGenerateUtil.generateNo(Constant.NO_GZS));
            ruleTreeEntity.setVersion(1);
            ruleTreeEntity.setCreateAt(now);
        }
        ruleTreeEntity.setId(null);
        ruleTreeEntity.setIsDelete(0);
        ruleTreeEntity.setUpdateAt(now);
        buildRuleTreeDetail(ruleTreeEntity);
        int insertDetail = ruleTreeDetailMapper.batchInsert(ruleTreeEntity.getDetailEntityList());
        if (insertDetail != ruleTreeEntity.getDetailEntityList().size()) {
            throw new DataBaseException("创建规则树失败");
        }
        int insert = ruleTreeMapper.insert(ruleTreeEntity);
        if (insert <= 0) {
            throw new DataBaseException("创建规则树失败");
        }
        return ResponseContent.success(String.format("%s规则树成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent update(RuleTreeEntity ruleTreeEntity) {
        Date now = new Date();
        RuleTreeDetailEntity oldRuleTreeDetailEntity = new RuleTreeDetailEntity();
        oldRuleTreeDetailEntity.setIsDelete(1);
        oldRuleTreeDetailEntity.setUpdateAt(now);
        int updateDetail = ruleTreeDetailMapper.update(oldRuleTreeDetailEntity,
                new UpdateWrapper<RuleTreeDetailEntity>().eq("rule_tree_no", ruleTreeEntity.getRuleTreeNo()).eq("is_delete", 0));
        if (updateDetail != ruleTreeEntity.getDetailEntityList().size()) {
            throw new DataBaseException("更新规则树失败");
        }
        RuleTreeEntity oldRuleTreeEntity = new RuleTreeEntity();
        oldRuleTreeEntity.setIsDelete(1);
        oldRuleTreeEntity.setUpdateAt(now);
        int update = ruleTreeMapper.update(oldRuleTreeEntity,
                new UpdateWrapper<RuleTreeEntity>().eq("rule_tree_no", ruleTreeEntity.getRuleTreeNo()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("更新规则树失败");
        }
        return this.create(ruleTreeEntity, true);
    }

    private void buildRuleTreeDetail(RuleTreeEntity ruleTreeEntity) {
        Date now = new Date();
        ruleTreeEntity.getDetailEntityList().forEach(detail -> {
            detail.setRuleTreeNo(ruleTreeEntity.getRuleTreeNo());
            detail.setIsDelete(0);
            detail.setCreateAt(ruleTreeEntity.getCreateAt());
            detail.setUpdateAt(now);
        });
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        RuleTreeEntity oldRuleTreeEntity = new RuleTreeEntity();
        oldRuleTreeEntity.setIsValid(status);
        oldRuleTreeEntity.setUpdateAt(new Date());
        int update = ruleTreeMapper.update(oldRuleTreeEntity,
                new UpdateWrapper<RuleTreeEntity>().eq("id", id));
        if (update < 1) {
            throw new DataBaseException("更新规则树状态失败");
        }
        return ResponseContent.success("更新规则树状态成功");
    }

    @Override
    public ResponseContent detail(Integer id) {
        return ResponseContent.success(ruleTreeMapper.queryDetailById(id));
    }

    @Override
    public ResponseContent dropdownList(RuleTreeQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        return ResponseContent.success(ruleTreeMapper.selectDropdownList(param.getLineNo(), lineList));
    }

    @Override
    public List<SceneStruct.RuleTree> queryRuleTreeByRuleTreeNos(Set<String> ruleTreeNos) {
        if (ruleTreeNos.isEmpty()) {
            return new ArrayList<>();
        }
        List<SceneStruct.RuleTree> ruleTreeList = ruleTreeMapper.queryRuleTreeByRuleTreeNos(ruleTreeNos);
        ruleTreeList.forEach(ruleTree -> {
            ruleTree.setDetailList(ruleTreeDetailMapper.queryDetailByRuleTreeNo(ruleTree.getNo()));
        });
        return ruleTreeList;
    }

    @Override
    public List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.RuleTree> ruleTreeList, List<SceneStruct.RuleTree> lastRuleTreeList) throws Exception {
        List<VersionDiffDetail> versionDiffDetailList = new ArrayList<>();
        Map<String, SceneStruct.RuleTree> lastRuleTreeMap = new HashMap<>();
        lastRuleTreeList.forEach(lastRuleTree -> lastRuleTreeMap.put(lastRuleTree.getNo(), lastRuleTree));

        List<String> ignoreList = new ArrayList<>();
        ignoreList.add("version");
        for (SceneStruct.RuleTree ruleTree : ruleTreeList) {
            List<DetailCompareResult> detailCompareResultList;
            if (lastRuleTreeMap.containsKey(ruleTree.getNo())) {
                SceneStruct.RuleTree lastRuleTree = lastRuleTreeMap.get(ruleTree.getNo());
                detailCompareResultList = CompareUtil.compare(lastRuleTree, ruleTree, ignoreList);
                lastRuleTreeList.remove(lastRuleTree);
            } else {
                detailCompareResultList = CompareUtil.compare(null, ruleTree, null);
            }
            if (!detailCompareResultList.isEmpty()) {
                versionDiffDetailList.add(new VersionDiffDetail(ruleTree.getNo(), ruleTree.getName(), detailCompareResultList));
            }
        }

        for (SceneStruct.RuleTree lastRuleTree : lastRuleTreeList) {
            List<DetailCompareResult> detailCompareResultList = CompareUtil.compare(lastRuleTree, null, null);
            versionDiffDetailList.add(new VersionDiffDetail(lastRuleTree.getNo(), lastRuleTree.getName(), detailCompareResultList));
        }
        return versionDiffDetailList;
    }

    @Override
    public ResponseContent updateRuleTreeDeployTime(List<SceneStruct.RuleTree> ruleTreeList, Date deployTime) {
        Integer update = ruleTreeMapper.updateDeployTimeBatch(ruleTreeList, deployTime);
        if (update != ruleTreeList.size()) {
            throw new DataBaseException("更新规则树上线时间异常");
        }
        return ResponseContent.success();
    }

}
