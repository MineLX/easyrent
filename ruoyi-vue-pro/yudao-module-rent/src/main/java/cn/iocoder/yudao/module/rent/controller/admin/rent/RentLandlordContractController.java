package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract.RentContractPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract.RentContractRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.contract.RentContractDO;
import cn.iocoder.yudao.module.rent.service.contract.RentContractService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 房东合同")
@RestController
@RequestMapping("/rent/landlord/contract")
@Validated
public class RentLandlordContractController {

    @Resource
    private RentContractService rentContractService;

    @GetMapping("/page")
    @Operation(summary = "获得合同列表")
    public CommonResult<PageResult<RentContractRespVO>> getContractPage(@Valid RentContractPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentContractDO> pageResult = rentContractService.getContractPageByLandlord(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentContractRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得合同详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentContractRespVO> getContract(@RequestParam("id") Long id) {
        RentContractDO contract = rentContractService.getContract(id);
        return success(BeanUtils.toBean(contract, RentContractRespVO.class));
    }

    @PostMapping("/sign")
    @Operation(summary = "签署合同")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> signContract(@RequestParam("id") Long id) {
        rentContractService.signContractByLandlord(id);
        return success(true);
    }

}
