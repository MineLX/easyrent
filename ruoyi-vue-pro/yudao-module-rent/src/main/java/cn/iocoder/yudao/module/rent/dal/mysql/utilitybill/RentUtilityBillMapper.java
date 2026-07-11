package cn.iocoder.yudao.module.rent.dal.mysql.utilitybill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.utilitybill.RentUtilityBillDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentUtilityBillMapper extends BaseMapperX<RentUtilityBillDO> {

    default PageResult<RentUtilityBillDO> selectPageByLandlord(Long landlordId, RentUtilityBillPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentUtilityBillDO>()
                .eq(RentUtilityBillDO::getLandlordId, landlordId)
                .eqIfPresent(RentUtilityBillDO::getLeaseId, pageReqVO.getLeaseId())
                .eqIfPresent(RentUtilityBillDO::getBillType, pageReqVO.getBillType())
                .eqIfPresent(RentUtilityBillDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentUtilityBillDO::getId));
    }

    default PageResult<RentUtilityBillDO> selectPageByRenter(Long renterId, RentUtilityBillPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentUtilityBillDO>()
                .eq(RentUtilityBillDO::getRenterId, renterId)
                .eqIfPresent(RentUtilityBillDO::getLeaseId, pageReqVO.getLeaseId())
                .eqIfPresent(RentUtilityBillDO::getBillType, pageReqVO.getBillType())
                .eqIfPresent(RentUtilityBillDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentUtilityBillDO::getId));
    }

}
