package cn.iocoder.yudao.module.rent.service.payment;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;
import cn.iocoder.yudao.module.rent.dal.dataobject.payment.RentPaymentDO;
import cn.iocoder.yudao.module.rent.dal.mysql.lease.RentLeaseMapper;
import cn.iocoder.yudao.module.rent.dal.mysql.payment.RentPaymentMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.LEASE_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.PAYMENT_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.PAYMENT_STATUS_NOT_ALLOW;

@Service
@Validated
public class RentPaymentServiceImpl implements RentPaymentService {

    @Resource
    private RentPaymentMapper rentPaymentMapper;

    @Resource
    private RentLeaseMapper rentLeaseMapper;

    @Override
    public Long createPayment(RentPaymentCreateReqVO createReqVO, Long tenantId) {
        RentLeaseDO lease = rentLeaseMapper.selectById(createReqVO.getLeaseId());
        if (lease == null) {
            throw exception(LEASE_NOT_EXISTS);
        }
        RentPaymentDO payment = BeanUtils.toBean(createReqVO, RentPaymentDO.class);
        payment.setRenterId(tenantId);
        payment.setLandlordId(lease.getLandlordId());
        payment.setHouseId(lease.getHouseId());
        payment.setPaymentNo("PAY" + System.currentTimeMillis());
        payment.setStatus(0);
        rentPaymentMapper.insert(payment);
        return payment.getId();
    }

    @Override
    public RentPaymentDO getPayment(Long id) {
        return rentPaymentMapper.selectById(id);
    }

    @Override
    public PageResult<RentPaymentDO> getPaymentPageByRenter(Long tenantId, RentPaymentPageReqVO pageReqVO) {
        return rentPaymentMapper.selectPageByRenter(tenantId, pageReqVO);
    }

    @Override
    public void confirmPayment(Long id, String transactionId) {
        RentPaymentDO payment = validatePaymentExists(id);
        if (payment.getStatus() != 0) {
            throw exception(PAYMENT_STATUS_NOT_ALLOW);
        }
        rentPaymentMapper.updateById(RentPaymentDO.builder()
                .id(id)
                .status(1)
                .transactionId(transactionId)
                .payTime(LocalDateTime.now())
                .build());
    }

    private RentPaymentDO validatePaymentExists(Long id) {
        RentPaymentDO payment = rentPaymentMapper.selectById(id);
        if (payment == null) {
            throw exception(PAYMENT_NOT_EXISTS);
        }
        return payment;
    }

}
