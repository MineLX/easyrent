package cn.iocoder.yudao.module.rent.controller.admin.rent;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHousePageReqVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHouseRespVO;
import cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house.RentHouseSaveReqVO;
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

@Tag(name = "管理后台 - 房东房源")
@RestController
@RequestMapping("/rent/landlord/house")
@Validated
public class RentLandlordHouseController {

    @Resource
    private RentHouseService rentHouseService;

    @PostMapping("/create")
    @Operation(summary = "创建房源")
    public CommonResult<Long> createHouse(@Valid @RequestBody RentHouseSaveReqVO createReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        createReqVO.setId(null);
        return success(rentHouseService.createHouse(createReqVO, userId));
    }

    @PutMapping("/update")
    @Operation(summary = "更新房源")
    public CommonResult<Boolean> updateHouse(@Valid @RequestBody RentHouseSaveReqVO updateReqVO) {
        rentHouseService.updateHouse(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除房源")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<Boolean> deleteHouse(@RequestParam("id") Long id) {
        rentHouseService.deleteHouse(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得房源")
    @Parameter(name = "id", description = "编号", required = true)
    public CommonResult<RentHouseRespVO> getHouse(@RequestParam("id") Long id) {
        RentHouseDO house = rentHouseService.getHouse(id);
        return success(BeanUtils.toBean(house, RentHouseRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得房源分页")
    public CommonResult<PageResult<RentHouseRespVO>> getHousePage(@Valid RentHousePageReqVO pageReqVO) {
        Long userId = SecurityFrameworkUtils.getLoginUserId();
        PageResult<RentHouseDO> pageResult = rentHouseService.getHousePageByLandlord(userId, pageReqVO);
        return success(BeanUtils.toBean(pageResult, RentHouseRespVO.class));
    }

}
