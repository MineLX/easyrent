package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair.RentRepairProcessReqVO;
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

@Tag(name = "管理后台 - 房东报修")
@RestController
@RequestMapping("/rent/landlord/repair")
@Validated
public class RentLandlordRepairController {

    @Resource
    private RentRepairService rentRepairService;

    @GetMapping("/page")
    @Operation(summary = "获得报修列表")
    public CommonResult<PageResult<RentRepairRespVO>> getRepairPage(@Valid RentRepairPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentRepairDO> pageResult = rentRepairService.getRepairPageByLandlord(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentRepairRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得报修详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentRepairRespVO> getRepair(@RequestParam("id") Long id) {
        RentRepairDO repair = rentRepairService.getRepair(id);
        return success(BeanUtils.toBean(repair, RentRepairRespVO.class));
    }

    @PostMapping("/process")
    @Operation(summary = "处理报修")
    public CommonResult<Boolean> processRepair(@Valid @RequestBody RentRepairProcessReqVO reqVO) {
        rentRepairService.processRepair(reqVO);
        return success(true);
    }

    @PostMapping("/complete")
    @Operation(summary = "完成报修")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> completeRepair(@RequestParam("id") Long id) {
        rentRepairService.completeRepair(id);
        return success(true);
    }

}
