package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationPageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.application.RentApplicationDO;
import cn.iocoder.yudao.module.rent.service.application.RentApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 房东申请")
@RestController
@RequestMapping("/rent/landlord/application")
@Validated
public class RentLandlordApplicationController {

    @Resource
    private RentApplicationService rentApplicationService;

    @GetMapping("/page")
    @Operation(summary = "获得申请列表")
    public CommonResult<PageResult<RentApplicationRespVO>> getApplicationPage(@Valid RentApplicationPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentApplicationDO> pageResult = rentApplicationService.getApplicationPageByLandlord(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentApplicationRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得申请详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentApplicationRespVO> getApplication(@RequestParam("id") Long id) {
        RentApplicationDO application = rentApplicationService.getApplication(id);
        return success(BeanUtils.toBean(application, RentApplicationRespVO.class));
    }

    @PostMapping("/approve")
    @Operation(summary = "同意申请")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> approveApplication(@RequestParam("id") Long id) {
        rentApplicationService.approveApplication(id);
        return success(true);
    }

    @PostMapping("/reject")
    @Operation(summary = "拒绝申请")
    public CommonResult<Boolean> rejectApplication(@RequestParam("id") Long id, @RequestParam("remark") String remark) {
        rentApplicationService.rejectApplication(id, remark);
        return success(true);
    }

}
