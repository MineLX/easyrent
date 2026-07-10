package cn.iocoder.yudao.module.rent.service.repair;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairProcessReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;
import cn.iocoder.yudao.module.rent.dal.dataobject.repair.RentRepairDO;
import cn.iocoder.yudao.module.rent.dal.mysql.lease.RentLeaseMapper;
import cn.iocoder.yudao.module.rent.dal.mysql.repair.RentRepairMapper;
import cn.iocoder.yudao.module.rent.enums.RentRepairStatusEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.LEASE_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.REPAIR_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.REPAIR_STATUS_NOT_ALLOW;

@Service
@Validated
public class RentRepairServiceImpl implements RentRepairService {

    @Resource
    private RentRepairMapper rentRepairMapper;

    @Resource
    private RentLeaseMapper rentLeaseMapper;

    @Override
    public Long createRepair(RentRepairCreateReqVO createReqVO, Long tenantId) {
        RentLeaseDO lease = rentLeaseMapper.selectById(createReqVO.getLeaseId());
        if (lease == null) {
            throw exception(LEASE_NOT_EXISTS);
        }
        RentRepairDO repair = BeanUtils.toBean(createReqVO, RentRepairDO.class);
        repair.setRenterId(tenantId);
        repair.setLandlordId(lease.getLandlordId());
        repair.setHouseId(lease.getHouseId());
        repair.setStatus(RentRepairStatusEnum.PENDING.getStatus());
        rentRepairMapper.insert(repair);
        return repair.getId();
    }

    @Override
    public RentRepairDO getRepair(Long id) {
        return rentRepairMapper.selectById(id);
    }

    @Override
    public PageResult<RentRepairDO> getRepairPageByLandlord(Long landlordId, RentRepairPageReqVO pageReqVO) {
        return rentRepairMapper.selectPageByLandlord(landlordId, pageReqVO);
    }

    @Override
    public PageResult<RentRepairDO> getRepairPageByRenter(Long tenantId, RentRepairPageReqVO pageReqVO) {
        return rentRepairMapper.selectPageByRenter(tenantId, pageReqVO);
    }

    @Override
    public void processRepair(RentRepairProcessReqVO reqVO) {
        RentRepairDO repair = validateRepairExists(reqVO.getId());
        if (!RentRepairStatusEnum.PENDING.getStatus().equals(repair.getStatus())) {
            throw exception(REPAIR_STATUS_NOT_ALLOW);
        }
        rentRepairMapper.updateById(RentRepairDO.builder()
                .id(reqVO.getId())
                .status(RentRepairStatusEnum.PROCESSING.getStatus())
                .processRemark(reqVO.getProcessRemark())
                .cost(reqVO.getCost())
                .build());
    }

    @Override
    public void completeRepair(Long id) {
        RentRepairDO repair = validateRepairExists(id);
        if (!RentRepairStatusEnum.PROCESSING.getStatus().equals(repair.getStatus())) {
            throw exception(REPAIR_STATUS_NOT_ALLOW);
        }
        rentRepairMapper.updateById(RentRepairDO.builder()
                .id(id)
                .status(RentRepairStatusEnum.COMPLETED.getStatus())
                .build());
    }

    @Override
    public void cancelRepair(Long id) {
        RentRepairDO repair = validateRepairExists(id);
        if (!RentRepairStatusEnum.PENDING.getStatus().equals(repair.getStatus())) {
            throw exception(REPAIR_STATUS_NOT_ALLOW);
        }
        rentRepairMapper.updateById(RentRepairDO.builder()
                .id(id)
                .status(RentRepairStatusEnum.CANCELLED.getStatus())
                .build());
    }

    private RentRepairDO validateRepairExists(Long id) {
        RentRepairDO repair = rentRepairMapper.selectById(id);
        if (repair == null) {
            throw exception(REPAIR_NOT_EXISTS);
        }
        return repair;
    }

}
