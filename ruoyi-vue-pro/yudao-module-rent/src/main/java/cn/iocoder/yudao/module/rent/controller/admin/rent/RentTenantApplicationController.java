package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application.RentApplicationCreateReqVO;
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

@Tag(name = "管理后台 - 租客申请")
@RestController
@RequestMapping("/rent/tenant/application")
@Validated
public class RentTenantApplicationController {

    @Resource
    private RentApplicationService rentApplicationService;

    @PostMapping("/create")
    @Operation(summary = "发起申请")
    public CommonResult<Long> createApplication(@Valid @RequestBody RentApplicationCreateReqVO createReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        return success(rentApplicationService.createApplication(createReqVO, userId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得申请列表")
    public CommonResult<PageResult<RentApplicationRespVO>> getApplicationPage(@Valid RentApplicationPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentApplicationDO> pageResult = rentApplicationService.getApplicationPageByTenant(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentApplicationRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得申请详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentApplicationRespVO> getApplication(@RequestParam("id") Long id) {
        RentApplicationDO application = rentApplicationService.getApplication(id);
        return success(BeanUtils.toBean(application, RentApplicationRespVO.class));
    }

    @PostMapping("/cancel")
    @Operation(summary = "取消申请")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> cancelApplication(@RequestParam("id") Long id) {
        rentApplicationService.cancelApplication(id);
        return success(true);
    }

}
