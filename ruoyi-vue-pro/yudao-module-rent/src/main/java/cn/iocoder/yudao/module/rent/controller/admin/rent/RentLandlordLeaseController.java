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

@Tag(name = "管理后台 - 房东租约")
@RestController
@RequestMapping("/rent/landlord/lease")
@Validated
public class RentLandlordLeaseController {

    @Resource
    private RentLeaseService rentLeaseService;

    @GetMapping("/page")
    @Operation(summary = "获得租约列表")
    public CommonResult<PageResult<RentLeaseRespVO>> getLeasePage(@Valid RentLeasePageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentLeaseDO> pageResult = rentLeaseService.getLeasePageByLandlord(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentLeaseRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得租约详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentLeaseRespVO> getLease(@RequestParam("id") Long id) {
        RentLeaseDO lease = rentLeaseService.getLease(id);
        return success(BeanUtils.toBean(lease, RentLeaseRespVO.class));
    }

    @PostMapping("/confirm-return")
    @Operation(summary = "确认退租")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> confirmReturn(@RequestParam("id") Long id) {
        rentLeaseService.confirmReturn(id);
        return success(true);
    }

}
