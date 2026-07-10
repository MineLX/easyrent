package cn.iocoder.yudao.module.rent.service.utilitybill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;
import cn.iocoder.yudao.module.rent.dal.dataobject.utilitybill.RentUtilityBillDO;
import cn.iocoder.yudao.module.rent.dal.mysql.lease.RentLeaseMapper;
import cn.iocoder.yudao.module.rent.dal.mysql.utilitybill.RentUtilityBillMapper;
import cn.iocoder.yudao.module.rent.enums.RentUtilityBillStatusEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.LEASE_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.UTILITY_BILL_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.UTILITY_BILL_STATUS_NOT_ALLOW;

@Service
@Validated
public class RentUtilityBillServiceImpl implements RentUtilityBillService {

    @Resource
    private RentUtilityBillMapper rentUtilityBillMapper;

    @Resource
    private RentLeaseMapper rentLeaseMapper;

    @Override
    public Long createUtilityBill(RentUtilityBillCreateReqVO createReqVO, Long landlordId) {
        RentLeaseDO lease = rentLeaseMapper.selectById(createReqVO.getLeaseId());
        if (lease == null) {
            throw exception(LEASE_NOT_EXISTS);
        }
        RentUtilityBillDO bill = BeanUtils.toBean(createReqVO, RentUtilityBillDO.class);
        bill.setLandlordId(landlordId);
        bill.setTenantId(lease.getTenantId());
        bill.setHouseId(lease.getHouseId());
        bill.setBillNo("UB" + System.currentTimeMillis());
        bill.setStatus(RentUtilityBillStatusEnum.UNPAID.getStatus());
        if (bill.getUsage() == null && bill.getPreviousReading() != null && bill.getCurrentReading() != null) {
            bill.setUsage(bill.getCurrentReading().subtract(bill.getPreviousReading()));
        }
        if (bill.getAmount() == null && bill.getUsage() != null && bill.getUnitPrice() != null) {
            bill.setAmount(bill.getUsage().multiply(bill.getUnitPrice()));
        }
        rentUtilityBillMapper.insert(bill);
        return bill.getId();
    }

    @Override
    public RentUtilityBillDO getUtilityBill(Long id) {
        return rentUtilityBillMapper.selectById(id);
    }

    @Override
    public PageResult<RentUtilityBillDO> getUtilityBillPageByLandlord(Long landlordId, RentUtilityBillPageReqVO pageReqVO) {
        return rentUtilityBillMapper.selectPageByLandlord(landlordId, pageReqVO);
    }

    @Override
    public PageResult<RentUtilityBillDO> getUtilityBillPageByTenant(Long tenantId, RentUtilityBillPageReqVO pageReqVO) {
        return rentUtilityBillMapper.selectPageByTenant(tenantId, pageReqVO);
    }

    @Override
    public void payUtilityBill(Long id) {
        RentUtilityBillDO bill = validateUtilityBillExists(id);
        if (!RentUtilityBillStatusEnum.UNPAID.getStatus().equals(bill.getStatus())) {
            throw exception(UTILITY_BILL_STATUS_NOT_ALLOW);
        }
        rentUtilityBillMapper.updateById(RentUtilityBillDO.builder()
                .id(id)
                .status(RentUtilityBillStatusEnum.PAID.getStatus())
                .build());
    }

    @Override
    public void testGenerateBills(Long leaseId) {
        RentLeaseDO lease = rentLeaseMapper.selectById(leaseId);
        if (lease == null) {
            throw exception(LEASE_NOT_EXISTS);
        }
        for (int i = 0; i < 3; i++) {
            RentUtilityBillDO bill = new RentUtilityBillDO();
            bill.setLeaseId(leaseId);
            bill.setHouseId(lease.getHouseId());
            bill.setLandlordId(lease.getLandlordId());
            bill.setTenantId(lease.getTenantId());
            bill.setBillNo("UB" + System.currentTimeMillis() + i);
            bill.setBillType(i % 2 == 0 ? "WATER" : "ELECTRIC");
            bill.setPreviousReading(BigDecimal.valueOf(100 * (i + 1)));
            bill.setCurrentReading(BigDecimal.valueOf(150 * (i + 1)));
            bill.setUsage(BigDecimal.valueOf(50 * (i + 1)));
            bill.setUnitPrice(i % 2 == 0 ? BigDecimal.valueOf(3.5) : BigDecimal.valueOf(0.8));
            bill.setAmount(BigDecimal.valueOf(50 * (i + 1)).multiply(i % 2 == 0 ? BigDecimal.valueOf(3.5) : BigDecimal.valueOf(0.8)));
            bill.setBillDate(LocalDateTime.now().minusMonths(i));
            bill.setDueDate(LocalDateTime.now().minusMonths(i).plusDays(15));
            bill.setStatus(RentUtilityBillStatusEnum.UNPAID.getStatus());
            bill.setRemark("测试生成账单");
            rentUtilityBillMapper.insert(bill);
        }
    }

    private RentUtilityBillDO validateUtilityBillExists(Long id) {
        RentUtilityBillDO bill = rentUtilityBillMapper.selectById(id);
        if (bill == null) {
            throw exception(UTILITY_BILL_NOT_EXISTS);
        }
        return bill;
    }

}
