package cn.iocoder.yudao.module.rent.service.lease;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.lease.RentLeasePageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;

public interface RentLeaseService {

    RentLeaseDO getLease(Long id);

    PageResult<RentLeaseDO> getLeasePageByLandlord(Long landlordId, RentLeasePageReqVO pageReqVO);

    PageResult<RentLeaseDO> getLeasePageByRenter(Long renterId, RentLeasePageReqVO pageReqVO);

    void confirmCheckIn(Long id);

    void requestReturn(Long id);

    void confirmReturn(Long id);

}
