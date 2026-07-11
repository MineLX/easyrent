package cn.iocoder.yudao.module.rent.service.application;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.application.RentApplicationDO;

import javax.validation.Valid;

public interface RentApplicationService {

    Long createApplication(@Valid RentApplicationCreateReqVO createReqVO, Long renterId);

    RentApplicationDO getApplication(Long id);

    PageResult<RentApplicationDO> getApplicationPageByLandlord(Long landlordId, RentApplicationPageReqVO pageReqVO);

    PageResult<RentApplicationDO> getApplicationPageByRenter(Long renterId, RentApplicationPageReqVO pageReqVO);

    void approveApplication(Long id);

    void rejectApplication(Long id, String remark);

    void cancelApplication(Long id);

}
