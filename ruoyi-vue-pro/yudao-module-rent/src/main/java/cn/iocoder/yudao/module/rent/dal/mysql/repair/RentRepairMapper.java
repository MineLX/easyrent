package cn.iocoder.yudao.module.rent.dal.mysql.repair;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.repair.RentRepairDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentRepairMapper extends BaseMapperX<RentRepairDO> {

    default PageResult<RentRepairDO> selectPageByLandlord(Long landlordId, RentRepairPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentRepairDO>()
                .eq(RentRepairDO::getLandlordId, landlordId)
                .eqIfPresent(RentRepairDO::getLeaseId, pageReqVO.getLeaseId())
                .eqIfPresent(RentRepairDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentRepairDO::getId));
    }

    default PageResult<RentRepairDO> selectPageByRenter(Long renterId, RentRepairPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentRepairDO>()
                .eq(RentRepairDO::getRenterId, renterId)
                .eqIfPresent(RentRepairDO::getLeaseId, pageReqVO.getLeaseId())
                .eqIfPresent(RentRepairDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentRepairDO::getId));
    }

}
