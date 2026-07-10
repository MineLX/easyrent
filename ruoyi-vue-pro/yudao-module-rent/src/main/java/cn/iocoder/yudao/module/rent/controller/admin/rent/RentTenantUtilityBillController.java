package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.utilitybill.RentUtilityBillDO;
import cn.iocoder.yudao.module.rent.service.utilitybill.RentUtilityBillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 租客水电费")
@RestController
@RequestMapping("/rent/tenant/utility-bill")
@Validated
public class RentTenantUtilityBillController {

    @Resource
    private RentUtilityBillService rentUtilityBillService;

    @GetMapping("/page")
    @Operation(summary = "获得账单列表")
    public CommonResult<PageResult<RentUtilityBillRespVO>> getUtilityBillPage(@Valid RentUtilityBillPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentUtilityBillDO> pageResult = rentUtilityBillService.getUtilityBillPageByRenter(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentUtilityBillRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得账单详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentUtilityBillRespVO> getUtilityBill(@RequestParam("id") Long id) {
        RentUtilityBillDO bill = rentUtilityBillService.getUtilityBill(id);
        return success(BeanUtils.toBean(bill, RentUtilityBillRespVO.class));
    }

    @PostMapping("/pay")
    @Operation(summary = "支付账单")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> payUtilityBill(@RequestParam("id") Long id) {
        rentUtilityBillService.payUtilityBill(id);
        return success(true);
    }

}
