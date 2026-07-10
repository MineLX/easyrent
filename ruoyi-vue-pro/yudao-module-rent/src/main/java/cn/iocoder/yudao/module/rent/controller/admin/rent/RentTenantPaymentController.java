package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment.RentPaymentRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.payment.RentPaymentDO;
import cn.iocoder.yudao.module.rent.service.payment.RentPaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.UUID;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 租客支付")
@RestController
@RequestMapping("/rent/tenant/payment")
@Validated
public class RentTenantPaymentController {

    @Resource
    private RentPaymentService rentPaymentService;

    @PostMapping("/create")
    @Operation(summary = "创建支付")
    public CommonResult<Long> createPayment(@Valid @RequestBody RentPaymentCreateReqVO createReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        return success(rentPaymentService.createPayment(createReqVO, userId));
    }

    @PostMapping("/confirm")
    @Operation(summary = "确认支付")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> confirmPayment(@RequestParam("id") Long id) {
        String transactionId = "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 20);
        rentPaymentService.confirmPayment(id, transactionId);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获得支付列表")
    public CommonResult<PageResult<RentPaymentRespVO>> getPaymentPage(@Valid RentPaymentPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentPaymentDO> pageResult = rentPaymentService.getPaymentPageByTenant(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentPaymentRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得支付详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentPaymentRespVO> getPayment(@RequestParam("id") Long id) {
        RentPaymentDO payment = rentPaymentService.getPayment(id);
        return success(BeanUtils.toBean(payment, RentPaymentRespVO.class));
    }

}
