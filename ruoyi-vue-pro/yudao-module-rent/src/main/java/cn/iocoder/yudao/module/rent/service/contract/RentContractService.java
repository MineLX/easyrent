package cn.iocoder.yudao.module.rent.service.contract;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract.RentContractPageReqVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.contract.RentContractDO;

public interface RentContractService {

    RentContractDO getContract(Long id);

    PageResult<RentContractDO> getContractPageByLandlord(Long landlordId, RentContractPageReqVO pageReqVO);

    PageResult<RentContractDO> getContractPageByTenant(Long tenantId, RentContractPageReqVO pageReqVO);

    void signContractByLandlord(Long id);

    void signContractByTenant(Long id);

}
