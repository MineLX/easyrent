package cn.iocoder.yudao.module.rent.dal.mysql.payment;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.payment.RentPaymentDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface RentPaymentMapper extends BaseMapperX<RentPaymentDO> {

    default PageResult<RentPaymentDO> selectPageByRenter(Long renterId, RentPaymentPageReqVO pageReqVO) {
        return selectPage(pageReqVO, new LambdaQueryWrapperX<RentPaymentDO>()
                .eq(RentPaymentDO::getRenterId, renterId)
                .eqIfPresent(RentPaymentDO::getLeaseId, pageReqVO.getLeaseId())
                .eqIfPresent(RentPaymentDO::getPaymentType, pageReqVO.getPaymentType())
                .eqIfPresent(RentPaymentDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(RentPaymentDO::getId));
    }

}
