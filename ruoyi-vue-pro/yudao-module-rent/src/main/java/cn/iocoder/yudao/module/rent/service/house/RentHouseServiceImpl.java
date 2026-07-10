package cn.iocoder.yudao.module.rent.service.house;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHousePageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHouseSaveReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.house.RentHouseDO;
import cn.iocoder.yudao.module.rent.dal.mysql.house.RentHouseMapper;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.rent.enums.ErrorCodeConstants.HOUSE_NOT_EXISTS;

@Service
@Validated
public class RentHouseServiceImpl implements RentHouseService {

    @Resource
    private RentHouseMapper rentHouseMapper;

    @Override
    public Long createHouse(RentHouseSaveReqVO createReqVO, Long landlordId) {
        RentHouseDO house = BeanUtils.toBean(createReqVO, RentHouseDO.class);
        house.setLandlordId(landlordId);
        rentHouseMapper.insert(house);
        return house.getId();
    }

    @Override
    public void updateHouse(RentHouseSaveReqVO updateReqVO) {
        validateHouseExists(updateReqVO.getId());
        RentHouseDO updateObj = BeanUtils.toBean(updateReqVO, RentHouseDO.class);
        rentHouseMapper.updateById(updateObj);
    }

    @Override
    public void deleteHouse(Long id) {
        validateHouseExists(id);
        rentHouseMapper.deleteById(id);
    }

    private void validateHouseExists(Long id) {
        if (rentHouseMapper.selectById(id) == null) {
            throw exception(HOUSE_NOT_EXISTS);
        }
    }

    @Override
    public RentHouseDO getHouse(Long id) {
        return rentHouseMapper.selectById(id);
    }

    @Override
    public PageResult<RentHouseDO> getHousePageByLandlord(Long landlordId, RentHousePageReqVO pageReqVO) {
        return rentHouseMapper.selectPageByLandlord(landlordId, pageReqVO);
    }

    @Override
    public PageResult<RentHouseDO> getHousePageForTenant(RentHousePageReqVO pageReqVO) {
        return rentHouseMapper.selectPageForTenant(pageReqVO);
    }

}
