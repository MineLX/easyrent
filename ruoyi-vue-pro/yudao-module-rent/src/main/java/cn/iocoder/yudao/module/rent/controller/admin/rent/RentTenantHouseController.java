package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHousePageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHouseRespVO;
import cn.iocoder.yudao.module.rent.dal.dataobject.house.RentHouseDO;
import cn.iocoder.yudao.module.rent.service.house.RentHouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 租客房源")
@RestController
@RequestMapping("/rent/tenant/house")
@Validated
public class RentTenantHouseController {

    @Resource
    private RentHouseService rentHouseService;

    @GetMapping("/page")
    @Operation(summary = "搜索房源")
    public CommonResult<PageResult<RentHouseRespVO>> searchHouse(@Valid RentHousePageReqVO pageReqVO) {
        PageResult<RentHouseDO> pageResult = rentHouseService.getHousePageForTenant(pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentHouseRespVO.class));
    }

    @GetMapping("/get")
    @Operation(summary = "获得房源详情")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentHouseRespVO> getHouse(@RequestParam("id") Long id) {
        RentHouseDO house = rentHouseService.getHouse(id);
        return success(BeanUtils.toBean(house, RentHouseRespVO.class));
    }

}
