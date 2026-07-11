package cn.iocoder.yudao.module.rent.service.repair;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairProcessReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.repair.RentRepairDO;

import javax.validation.Valid;

public interface RentRepairService {

    Long createRepair(@Valid RentRepairCreateReqVO createReqVO, Long tenantId);

    RentRepairDO getRepair(Long id);

    PageResult<RentRepairDO> getRepairPageByLandlord(Long landlordId, RentRepairPageReqVO pageReqVO);

    PageResult<RentRepairDO> getRepairPageByRenter(Long tenantId, RentRepairPageReqVO pageReqVO);

    void processRepair(RentRepairProcessReqVO reqVO);

    void completeRepair(Long id);

    void cancelRepair(Long id);

}
