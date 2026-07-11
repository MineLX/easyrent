package cn.iocoder.yudao.module.rent.service.lease;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.lease.RentLeasePageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;
import cn.iocoder.yudao.module.rent.dal.mysql.lease.RentLeaseMapper;
import cn.iocoder.yudao.module.rent.enums.RentLeaseStatusEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.LEASE_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.LEASE_STATUS_NOT_ALLOW;

@Service
@Validated
public class RentLeaseServiceImpl implements RentLeaseService {

    @Resource
    private RentLeaseMapper rentLeaseMapper;

    @Override
    public RentLeaseDO getLease(Long id) {
        return rentLeaseMapper.selectById(id);
    }

    @Override
    public PageResult<RentLeaseDO> getLeasePageByLandlord(Long landlordId, RentLeasePageReqVO pageReqVO) {
        return rentLeaseMapper.selectPageByLandlord(landlordId, pageReqVO);
    }

    @Override
    public PageResult<RentLeaseDO> getLeasePageByRenter(Long renterId, RentLeasePageReqVO pageReqVO) {
        return rentLeaseMapper.selectPageByRenter(renterId, pageReqVO);
    }

    @Override
    public void confirmCheckIn(Long id) {
        RentLeaseDO lease = validateLeaseExists(id);
        if (!RentLeaseStatusEnum.WAIT_SIGN.getStatus().equals(lease.getStatus())) {
            throw exception(LEASE_STATUS_NOT_ALLOW);
        }
        rentLeaseMapper.updateById(RentLeaseDO.builder()
                .id(id)
                .status(RentLeaseStatusEnum.RENTING.getStatus())
                .build());
    }

    @Override
    public void requestReturn(Long id) {
        RentLeaseDO lease = validateLeaseExists(id);
        if (!RentLeaseStatusEnum.RENTING.getStatus().equals(lease.getStatus())) {
            throw exception(LEASE_STATUS_NOT_ALLOW);
        }
        rentLeaseMapper.updateById(RentLeaseDO.builder()
                .id(id)
                .status(RentLeaseStatusEnum.WAIT_RETURN.getStatus())
                .build());
    }

    @Override
    public void confirmReturn(Long id) {
        RentLeaseDO lease = validateLeaseExists(id);
        if (!RentLeaseStatusEnum.WAIT_RETURN.getStatus().equals(lease.getStatus())) {
            throw exception(LEASE_STATUS_NOT_ALLOW);
        }
        rentLeaseMapper.updateById(RentLeaseDO.builder()
                .id(id)
                .status(RentLeaseStatusEnum.RETURNED.getStatus())
                .build());
    }

    private RentLeaseDO validateLeaseExists(Long id) {
        RentLeaseDO lease = rentLeaseMapper.selectById(id);
        if (lease == null) {
            throw exception(LEASE_NOT_EXISTS);
        }
        return lease;
    }

}
