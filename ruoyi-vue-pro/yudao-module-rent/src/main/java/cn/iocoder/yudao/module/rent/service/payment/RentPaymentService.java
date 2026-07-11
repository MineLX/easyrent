package cn.iocoder.yudao.module.rent.service.payment;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.payment.RentPaymentDO;

import javax.validation.Valid;

public interface RentPaymentService {

    Long createPayment(@Valid RentPaymentCreateReqVO createReqVO, Long tenantId);

    RentPaymentDO getPayment(Long id);

    PageResult<RentPaymentDO> getPaymentPageByRenter(Long tenantId, RentPaymentPageReqVO pageReqVO);

    void confirmPayment(Long id, String transactionId);

}
