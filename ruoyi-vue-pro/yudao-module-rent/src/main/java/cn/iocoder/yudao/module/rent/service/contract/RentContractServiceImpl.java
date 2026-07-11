package cn.iocoder.yudao.module.rent.service.contract;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract.RentContractPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.contract.RentContractDO;
import cn.iocoder.yudao.module.rent.dal.mysql.contract.RentContractMapper;
import cn.iocoder.yudao.module.rent.enums.RentContractStatusEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.CONTRACT_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.CONTRACT_STATUS_NOT_ALLOW;

@Service
@Validated
public class RentContractServiceImpl implements RentContractService {

    @Resource
    private RentContractMapper rentContractMapper;

    @Override
    public RentContractDO getContract(Long id) {
        return rentContractMapper.selectById(id);
    }

    @Override
    public PageResult<RentContractDO> getContractPageByLandlord(Long landlordId, RentContractPageReqVO pageReqVO) {
        return rentContractMapper.selectPageByLandlord(landlordId, pageReqVO);
    }

    @Override
    public PageResult<RentContractDO> getContractPageByRenter(Long renterId, RentContractPageReqVO pageReqVO) {
        return rentContractMapper.selectPageByRenter(renterId, pageReqVO);
    }

    @Override
    public void signContractByLandlord(Long id) {
        RentContractDO contract = validateContractExists(id);
        if (RentContractStatusEnum.SIGNED.getStatus().equals(contract.getStatus())
                || RentContractStatusEnum.TERMINATED.getStatus().equals(contract.getStatus())) {
            throw exception(CONTRACT_STATUS_NOT_ALLOW);
        }
        Integer newStatus = contract.getTenantSignature() != null
                ? RentContractStatusEnum.SIGNED.getStatus()
                : RentContractStatusEnum.PARTIAL_SIGNED.getStatus();
        rentContractMapper.updateById(RentContractDO.builder()
                .id(id)
                .landlordSignature("signed")
                .landlordSignTime(LocalDateTime.now())
                .status(newStatus)
                .build());
    }

    @Override
    public void signContractByTenant(Long id) {
        RentContractDO contract = validateContractExists(id);
        if (RentContractStatusEnum.SIGNED.getStatus().equals(contract.getStatus())
                || RentContractStatusEnum.TERMINATED.getStatus().equals(contract.getStatus())) {
            throw exception(CONTRACT_STATUS_NOT_ALLOW);
        }
        Integer newStatus = contract.getLandlordSignature() != null
                ? RentContractStatusEnum.SIGNED.getStatus()
                : RentContractStatusEnum.PARTIAL_SIGNED.getStatus();
        rentContractMapper.updateById(RentContractDO.builder()
                .id(id)
                .tenantSignature("signed")
                .tenantSignTime(LocalDateTime.now())
                .status(newStatus)
                .build());
    }

    private RentContractDO validateContractExists(Long id) {
        RentContractDO contract = rentContractMapper.selectById(id);
        if (contract == null) {
            throw exception(CONTRACT_NOT_EXISTS);
        }
        return contract;
    }

}
