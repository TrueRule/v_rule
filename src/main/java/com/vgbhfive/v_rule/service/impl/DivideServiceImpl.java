package com.vgbhfive.v_rule.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.vgbhfive.v_rule.common.config.AuditMetaObjectHandler;
import com.vgbhfive.v_rule.common.constants.Constant;
import com.vgbhfive.v_rule.common.enums.ProductType;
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
import com.vgbhfive.v_rule.dto.divide.DivideListDto;
import com.vgbhfive.v_rule.dto.divide.DivideQueryParam;
import com.vgbhfive.v_rule.entity.DivideEntity;
import com.vgbhfive.v_rule.entity.DivideProductEntity;
import com.vgbhfive.v_rule.mapper.DivideMapper;
import com.vgbhfive.v_rule.mapper.DivideProductMapper;
import com.vgbhfive.v_rule.service.DivideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/11/28 15:51
 */
@Service
public class DivideServiceImpl implements DivideService {

    @Autowired
    private DivideMapper divideMapper;
    @Autowired
    private DivideProductMapper divideProductMapper;
    @Autowired
    private AuditMetaObjectHandler auditMetaObjectHandler;
    @Resource
    private NoGenerateUtil noGenerateUtil;

    @Override
    public ResponseContent queryList(DivideQueryParam param) {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        param.setLineNoList(lineList);
        int start = (param.getCurrPage() - 1) * param.getLimit();
        int limit = param.getLimit();

        List<DivideListDto> divideListDtoList = Objects.isNull(lineList) || !lineList.isEmpty() ?
                divideMapper.queryList(param, start, limit) : new ArrayList<>();
        int totalCount = Objects.isNull(lineList) || !lineList.isEmpty() ?
                divideMapper.queryTotalCount(param) : 0;

        int totalPage = totalCount == 0 ? 0 : (totalCount - 1) / limit + 1;
        PageResponse<DivideListDto> result = new PageResponse<>(param.getCurrPage(), limit, totalCount, totalPage, divideListDtoList);
        return ResponseContent.success(result);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent create(DivideEntity divideEntity, boolean isUpdate) {
        if (isUpdate) {
            divideEntity.setVersion(divideEntity.getVersion() + 1);
        } else {
            divideEntity.setDivideNo(noGenerateUtil.generateNo(Constant.NO_FLQ));
            divideEntity.setVersion(1);
        }
        List<DivideProductEntity> productEntityList = buildProductEntityList(divideEntity);
        productEntityList.forEach(auditMetaObjectHandler::fillInsert);
        Integer insertProduct = divideProductMapper.batchInsert(productEntityList);
        if (insertProduct != divideEntity.getProductEntityList().size()) {
            throw new DataBaseException("创建分流器失败");
        }
        divideEntity.setId(null);
        divideEntity.setIsDelete(0);
        int insert = divideMapper.insert(divideEntity);
        if (insert < 1) {
            throw new DataBaseException("创建分流器失败");
        }
        return ResponseContent.success(String.format("%s分流器成功", isUpdate ? "修改" : "新增"));
    }

    @Override
    public ResponseContent detail(Integer id) {
        return ResponseContent.success(divideMapper.queryDetailById(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ResponseContent update(DivideEntity divideEntity) {
        if (Objects.isNull(divideEntity.getVersion())) {
            throw new ParamException("版本号不能为空");
        }
        DivideEntity current = divideMapper.selectById(divideEntity.getId());
        if (current == null || !Integer.valueOf(0).equals(current.getIsDelete())) {
            throw new DataBaseException("修改分流器失败");
        }
        if (!Objects.equals(current.getVersion(), divideEntity.getVersion())) {
            throw new ParamException("数据已被修改，请刷新后重试");
        }
        DivideEntity oldDivideEntity = new DivideEntity();
        oldDivideEntity.setIsDelete(1);
        int update = divideMapper.update(oldDivideEntity,
                new UpdateWrapper<DivideEntity>().eq("id", divideEntity.getId()).eq("is_delete", 0));
        if (update < 1) {
            throw new DataBaseException("修改分流器失败");
        }
        DivideProductEntity oldDivideProductEntity = new DivideProductEntity();
        oldDivideProductEntity.setIsDelete(1);
        divideProductMapper.update(oldDivideProductEntity,
                new UpdateWrapper<DivideProductEntity>().eq("divide_no", divideEntity.getDivideNo()).eq("is_delete", 0));
        return this.create(divideEntity, true);
    }

    @Override
    public ResponseContent updateValid(Integer id, Integer status) {
        if (Objects.isNull(id)) {
            throw new ParamException("无效参数");
        }
        DivideEntity oldDivideEntity = new DivideEntity();
        oldDivideEntity.setIsValid(status);
        int update = divideMapper.update(oldDivideEntity,
                new UpdateWrapper<DivideEntity>().eq("id", id));
        if (update < 1) {
            throw new DataBaseException("更新分流器状态失败");
        }
        return ResponseContent.success("更新分流器状态成功");
    }

    private List<DivideProductEntity> buildProductEntityList(DivideEntity divideEntity) {
        List<DivideProductEntity> productEntityList = new ArrayList<>();
        divideEntity.getProductEntityList().forEach(productEntity -> {
            productEntity.setId(null);
            productEntity.setDivideNo(divideEntity.getDivideNo());
            productEntity.setVersion(divideEntity.getVersion());
            productEntity.setIsDelete(0);
            productEntityList.add(productEntity);
        });
        return productEntityList;
    }

    @Override
    public List<SceneStruct.Divide> queryDivideBySceneNo(String sceneNo) {
        List<SceneStruct.Divide> divideList = divideMapper.queryDivideBySceneNo(sceneNo);
        divideList.forEach(divide -> {
            List<String> allProductNoList = new ArrayList<>();
            List<String> interestNoList = divideProductMapper.queryProductNoListByDivideNo(divide.getNo(), ProductType.INTEREST.getType());
            List<String> periodNoList = divideProductMapper.queryProductNoListByDivideNo(divide.getNo(), ProductType.PERIOD.getType());
            List<String> dynamicPeriodNoList = divideProductMapper.queryProductNoListByDivideNo(divide.getNo(), ProductType.DYNAMIC_PERIOD.getType());
            List<String> limitNoList = divideProductMapper.queryProductNoListByDivideNo(divide.getNo(), ProductType.LIMIT.getType());
            List<String> dynamicLimitNoList = divideProductMapper.queryProductNoListByDivideNo(divide.getNo(), ProductType.DYNAMIC_LIMIT.getType());
            List<String> customNoList = divideProductMapper.queryProductNoListByDivideNo(divide.getNo(), ProductType.CUSTOM.getType());
            divide.setProductInterestNoList(interestNoList);
            divide.setProductPeriodNoList(periodNoList);
            divide.setProductDynamicPeriodNoList(dynamicPeriodNoList);
            divide.setProductLimitNoList(limitNoList);
            divide.setProductDynamicLimitNoList(dynamicLimitNoList);
            divide.setProductCustomNoList(customNoList);
            allProductNoList.addAll(interestNoList);
            allProductNoList.addAll(periodNoList);
            allProductNoList.addAll(dynamicPeriodNoList);
            allProductNoList.addAll(limitNoList);
            allProductNoList.addAll(dynamicLimitNoList);
            allProductNoList.addAll(customNoList);
            divide.setProductNoList(allProductNoList);
        });
        if (divideList.isEmpty()) {
            throw new ParamException("scene no divide!");
        }
        return divideList;
    }

    @Override
    public List<VersionDiffDetail> queryDeployDiff(List<SceneStruct.Divide> divideList, List<SceneStruct.Divide> lastDivideList) throws Exception {
        List<VersionDiffDetail> versionDiffDetailList = new ArrayList<>();
        // 上次发布分流器
        Map<String, SceneStruct.Divide> lastDivideMap = new HashMap<>();
        lastDivideList.forEach(divide -> lastDivideMap.put(divide.getNo(), divide));

        // 与最近一次上线版本分流器对比
        List<String> ignoreList = new ArrayList<>();
        ignoreList.add("productNoList");
        ignoreList.add("productInterestNoList");
        ignoreList.add("productPeriodNoList");
        ignoreList.add("productLimitNoList");
        ignoreList.add("productCustomNoList");
        ignoreList.add("version");
        ignoreList.add("isValid");
        for (SceneStruct.Divide divide : divideList) {
            List<DetailCompareResult> detailCompareResultList;
            if (lastDivideMap.containsKey(divide.getNo())) {
                SceneStruct.Divide lastDivide = lastDivideMap.get(divide.getNo());
                detailCompareResultList = CompareUtil.compare(lastDivide, divide, ignoreList);
                lastDivideList.remove(lastDivide);
            } else {
                // 现在多配置的分流器
                detailCompareResultList = CompareUtil.compare(null, divide, ignoreList);
            }
            if (!detailCompareResultList.isEmpty()) {
                versionDiffDetailList.add(new VersionDiffDetail(divide.getNo(), divide.getName(), detailCompareResultList));
            }
        }

        // 相比现在多配置的分流器
        for (SceneStruct.Divide lastDeployDivide : lastDivideList) {
            List<DetailCompareResult> detailCompareResultList = CompareUtil.compare(lastDeployDivide, null, ignoreList);
            versionDiffDetailList.add(new VersionDiffDetail(lastDeployDivide.getNo(), lastDeployDivide.getName(), detailCompareResultList));
        }
        return versionDiffDetailList;
    }

    @Override
    public ResponseContent updateDivideDeployTime(List<SceneStruct.Divide> divideList, Date deployTime) {
        DivideEntity auditEntity = new DivideEntity();
        auditMetaObjectHandler.fillUpdate(auditEntity);
        Integer update = divideMapper.updateDeployTimeBatch(divideList, deployTime, auditEntity);
        if (update != divideList.size()) {
            throw new DataBaseException("更新分流器上线时间失败");
        }
        return ResponseContent.success();
    }

    @Override
    public ResponseContent dropdownList() {
        List<String> lineList = (List<String>) RequestHolder.get().get(Constant.LINE_PERMISSION_SET);
        return ResponseContent.success(divideMapper.selectDropdownList(lineList));
    }

}
