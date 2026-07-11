package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill.RentUtilityBillCreateReqVO;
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

@Tag(name = "管理后台 - 房东水电费")
@RestController
@RequestMapping("/rent/landlord/utility-bill")
@Validated
public class RentLandlordUtilityBillController {

    @Resource
    private RentUtilityBillService rentUtilityBillService;

    @PostMapping("/create")
    @Operation(summary = "创建账单")
    public CommonResult<Long> createUtilityBill(@Valid @RequestBody RentUtilityBillCreateReqVO createReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        return success(rentUtilityBillService.createUtilityBill(createReqVO, userId));
    }

    @GetMapping("/page")
    @Operation(summary = "获得账单列表")
    public CommonResult<PageResult<RentUtilityBillRespVO>> getUtilityBillPage(@Valid RentUtilityBillPageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentUtilityBillDO> pageResult = rentUtilityBillService.getUtilityBillPageByLandlord(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentUtilityBillRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得账单详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentUtilityBillRespVO> getUtilityBill(@RequestParam("id") Long id) {
        RentUtilityBillDO bill = rentUtilityBillService.getUtilityBill(id);
        return success(BeanUtils.toBean(bill, RentUtilityBillRespVO.class));
    }

    @PostMapping("/test-generate")
    @Operation(summary = "测试生成账单")
    @Parameter(name = "leaseId", description = "租约ID", required = true)
    public CommonResult<Boolean> testGenerateBills(@RequestParam("leaseId") Long leaseId) {
        rentUtilityBillService.testGenerateBills(leaseId);
        return success(true);
    }

}
