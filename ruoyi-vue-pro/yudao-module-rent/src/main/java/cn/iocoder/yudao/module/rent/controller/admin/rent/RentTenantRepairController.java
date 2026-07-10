package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairCreateReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.repair.RentRepairDO;
import cn.iocoder.yudao.module.rent.service.repair.RentRepairService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 租客报修")
@RestController
@RequestMapping("/rent/tenant/repair")
@Validated
public class RentTenantRepairController {

    @Resource
    private RentRepairService rentRepairService;

    @PostMapping("/create")
    @Operation(summary = "发起报修")
    public CommonResult<Long> createRepair(@Valid @RequestBody RentRepairCreateReqVO createReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        return success(rentRepairService.createRepair(createReqVO, userId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得报修列表")
    public CommonResult<PageResult<RentRepairRespVO>> getRepairPage(@Valid RentRepairPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentRepairDO> pageResult = rentRepairService.getRepairPageByTenant(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentRepairRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得报修详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentRepairRespVO> getRepair(@RequestParam("id") Long id) {
        RentRepairDO repair = rentRepairService.getRepair(id);
        return success(BeanUtils.toBean(repair, RentRepairRespVO.class));
    }

    @PostMapping("/cancel")
    @Operation(summary = "取消报修")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> cancelRepair(@RequestParam("id") Long id) {
        rentRepairService.cancelRepair(id);
        return success(true);
    }

}
