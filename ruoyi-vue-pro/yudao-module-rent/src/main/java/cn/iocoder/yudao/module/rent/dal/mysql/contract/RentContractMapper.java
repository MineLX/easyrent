package cn.iocoder.yudao.module.rent.dal.mysql.contract;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract.RentContractPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.contract.RentContractDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentContractMapper extends BaseMapperX<RentContractDO> {

    default PageResult<RentContractDO> selectPageByLandlord(Long landlordId, RentContractPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentContractDO>()
                .eq(RentContractDO::getLandlordId, landlordId)
                .eqIfPresent(RentContractDO::getHouseId, pageReqVO.getHouseId())
                .eqIfPresent(RentContractDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentContractDO::getId));
    }

    default PageResult<RentContractDO> selectPageByTenant(Long tenantId, RentContractPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentContractDO>()
                .eq(RentContractDO::getTenantId, tenantId)
                .eqIfPresent(RentContractDO::getHouseId, pageReqVO.getHouseId())
                .eqIfPresent(RentContractDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentContractDO::getId));
    }

}
