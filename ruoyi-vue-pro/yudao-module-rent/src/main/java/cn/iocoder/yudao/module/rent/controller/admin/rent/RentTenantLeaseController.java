package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.lease.RentLeasePageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.lease.RentLeaseRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.lease.RentLeaseDO;
import cn.iocoder.yudao.module.rent.service.lease.RentLeaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 租客租约")
@RestController
@RequestMapping("/rent/tenant/lease")
@Validated
public class RentTenantLeaseController {

    @Resource
    private RentLeaseService rentLeaseService;

    @GetMapping("/page")
    @Operation(summary = "获得租约列表")
    public CommonResult<PageResult<RentLeaseRespVO>> getLeasePage(@Valid RentLeasePageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentLeaseDO> pageResult = rentLeaseService.getLeasePageByRenter(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentLeaseRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得租约详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentLeaseRespVO> getLease(@RequestParam("id") Long id) {
        RentLeaseDO lease = rentLeaseService.getLease(id);
        return success(BeanUtils.toBean(lease, RentLeaseRespVO.class));
    }

    @PostMapping("/confirm-check-in")
    @Operation(summary = "确认入住")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> confirmCheckIn(@RequestParam("id") Long id) {
        rentLeaseService.confirmCheckIn(id);
        return success(true);
    }

    @PostMapping("/request-return")
    @Operation(summary = "发起退租")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> requestReturn(@RequestParam("id") Long id) {
        rentLeaseService.requestReturn(id);
        return success(true);
    }

}
