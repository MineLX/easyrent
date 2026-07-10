package cn.iocoder.yudao.module.rent.service.application;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.application.RentApplicationDO;
import cn.iocoder.yudao.module.rent.dal.dataobject.house.RentHouseDO;
import cn.iocoder.yudao.module.rent.dal.mysql.application.RentApplicationMapper;
import cn.iocoder.yudao.module.rent.dal.mysql.house.RentHouseMapper;
import cn.iocoder.yudao.module.rent.enums.RentApplicationStatusEnum;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.APPLICATION_NOT_EXISTS;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.APPLICATION_STATUS_NOT_ALLOW;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.HOUSE_NOT_EXISTS;

@Service
@Validated
public class RentApplicationServiceImpl implements RentApplicationService {

    @Resource
    private RentApplicationMapper rentApplicationMapper;

    @Resource
    private RentHouseMapper rentHouseMapper;

    @Override
    public Long createApplication(RentApplicationCreateReqVO createReqVO, Long tenantId) {
        RentHouseDO house = rentHouseMapper.selectById(createReqVO.getHouseId());
        if (house == null) {
            throw exception(HOUSE_NOT_EXISTS);
        }
        RentApplicationDO application = BeanUtils.toBean(createReqVO, RentApplicationDO.class);
        application.setTenantId(tenantId);
        application.setLandlordId(house.getLandlordId());
        application.setStatus(RentApplicationStatusEnum.PENDING.getStatus());
        rentApplicationMapper.insert(application);
        return application.getId();
    }

    @Override
    public RentApplicationDO getApplication(Long id) {
        return rentApplicationMapper.selectById(id);
    }

    @Override
    public PageResult<RentApplicationDO> getApplicationPageByLandlord(Long landlordId, RentApplicationPageReqVO pageReqVO) {
        return rentApplicationMapper.selectPageByLandlord(landlordId, pageReqVO);
    }

    @Override
    public PageResult<RentApplicationDO> getApplicationPageByTenant(Long tenantId, RentApplicationPageReqVO pageReqVO) {
        return rentApplicationMapper.selectPageByTenant(tenantId, pageReqVO);
    }

    @Override
    public void approveApplication(Long id) {
        RentApplicationDO application = validateApplicationExists(id);
        if (!RentApplicationStatusEnum.PENDING.getStatus().equals(application.getStatus())) {
            throw exception(APPLICATION_STATUS_NOT_ALLOW);
        }
        rentApplicationMapper.updateById(RentApplicationDO.builder()
                .id(id)
                .status(RentApplicationStatusEnum.APPROVED.getStatus())
                .build());
    }

    @Override
    public void rejectApplication(Long id, String remark) {
        RentApplicationDO application = validateApplicationExists(id);
        if (!RentApplicationStatusEnum.PENDING.getStatus().equals(application.getStatus())) {
            throw exception(APPLICATION_STATUS_NOT_ALLOW);
        }
        rentApplicationMapper.updateById(RentApplicationDO.builder()
                .id(id)
                .status(RentApplicationStatusEnum.REJECTED.getStatus())
                .remark(remark)
                .build());
    }

    @Override
    public void cancelApplication(Long id) {
        RentApplicationDO application = validateApplicationExists(id);
        if (!RentApplicationStatusEnum.PENDING.getStatus().equals(application.getStatus())) {
            throw exception(APPLICATION_STATUS_NOT_ALLOW);
        }
        rentApplicationMapper.updateById(RentApplicationDO.builder()
                .id(id)
                .status(RentApplicationStatusEnum.CANCELLED.getStatus())
                .build());
    }

    private RentApplicationDO validateApplicationExists(Long id) {
        RentApplicationDO application = rentApplicationMapper.selectById(id);
        if (application == null) {
            throw exception(APPLICATION_NOT_EXISTS);
        }
        return application;
    }

}
