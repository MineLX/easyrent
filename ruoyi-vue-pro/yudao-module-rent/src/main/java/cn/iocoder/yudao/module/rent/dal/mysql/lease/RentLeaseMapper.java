package cn.iocoder.yudao.module.rent.dal.mysql.lease;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.lease.RentLeasePageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentLeaseMapper extends BaseMapperX<RentLeaseDO> {

    default PageResult<RentLeaseDO> selectPageByLandlord(Long landlordId, RentLeasePageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentLeaseDO>()
                .eq(RentLeaseDO::getLandlordId, landlordId)
                .eqIfPresent(RentLeaseDO::getHouseId, pageReqVO.getHouseId())
                .eqIfPresent(RentLeaseDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentLeaseDO::getId));
    }

    default PageResult<RentLeaseDO> selectPageByRenter(Long renterId, RentLeasePageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentLeaseDO>()
                .eq(RentLeaseDO::getRenterId, renterId)
                .eqIfPresent(RentLeaseDO::getHouseId, pageReqVO.getHouseId())
                .eqIfPresent(RentLeaseDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentLeaseDO::getId));
    }

}
