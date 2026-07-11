package cn.iocoder.yudao.module.rent.service.house;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHousePageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHouseSaveReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.house.RentHouseDO;

import javax.validation.Valid;

public interface RentHouseService {

    Long createHouse(@Valid RentHouseSaveReqVO createReqVO, Long landlordId);

    void updateHouse(@Valid RentHouseSaveReqVO updateReqVO);

    void deleteHouse(Long id);

    RentHouseDO getHouse(Long id);

    PageResult<RentHouseDO> getHousePageByLandlord(Long landlordId, RentHousePageReqVO pageReqVO);

    PageResult<RentHouseDO> getHousePageForTenant(RentHousePageReqVO pageReqVO);

}
