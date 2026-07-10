package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 房源分页 Request VO")
@Data
public class RentHousePageReqVO extends PageParam {

    @Schema(description = "房源名称", example = "阳光公寓")
    private String houseName;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "区域")
    private String district;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "最低租金")
    private BigDecimal minRentAmount;

    @Schema(description = "最高租金")
    private BigDecimal maxRentAmount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
