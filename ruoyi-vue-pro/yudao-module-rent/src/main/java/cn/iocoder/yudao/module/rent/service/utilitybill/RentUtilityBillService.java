package cn.iocoder.yudao.module.rent.service.utilitybill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.utilitybill.RentUtilityBillDO;

import javax.validation.Valid;

public interface RentUtilityBillService {

    Long createUtilityBill(@Valid RentUtilityBillCreateReqVO createReqVO, Long landlordId);

    RentUtilityBillDO getUtilityBill(Long id);

    PageResult<RentUtilityBillDO> getUtilityBillPageByLandlord(Long landlordId, RentUtilityBillPageReqVO pageReqVO);

    PageResult<RentUtilityBillDO> getUtilityBillPageByTenant(Long tenantId, RentUtilityBillPageReqVO pageReqVO);

    void payUtilityBill(Long id);

    void testGenerateBills(Long leaseId);

}
