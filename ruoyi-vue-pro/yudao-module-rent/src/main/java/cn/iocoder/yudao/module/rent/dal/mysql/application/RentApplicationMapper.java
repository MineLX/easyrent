package cn.iocoder.yudao.module.rent.dal.mysql.application;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.application.RentApplicationDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentApplicationMapper extends BaseMapperX<RentApplicationDO> {

    default PageResult<RentApplicationDO> selectPageByLandlord(Long landlordId, RentApplicationPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentApplicationDO>()
                .eq(RentApplicationDO::getLandlordId, landlordId)
                .eqIfPresent(RentApplicationDO::getHouseId, pageReqVO.getHouseId())
                .eqIfPresent(RentApplicationDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentApplicationDO::getId));
    }

    default PageResult<RentApplicationDO> selectPageByTenant(Long tenantId, RentApplicationPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentApplicationDO>()
                .eq(RentApplicationDO::getTenantId, tenantId)
                .eqIfPresent(RentApplicationDO::getHouseId, pageReqVO.getHouseId())
                .eqIfPresent(RentApplicationDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentApplicationDO::getId));
    }

}
