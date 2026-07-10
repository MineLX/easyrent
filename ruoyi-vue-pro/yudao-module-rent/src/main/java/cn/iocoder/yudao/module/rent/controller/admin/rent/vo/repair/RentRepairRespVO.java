package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 报修 Response VO")
@Data
public class RentRepairRespVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "租约ID")
    private Long leaseId;

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "租客ID")
    private Long renterId;

    @Schema(description = "房东ID")
    private Long landlordId;

    @Schema(description = "报修类型")
    private String type;

    @Schema(description = "报修内容")
    private String content;

    @Schema(description = "照片")
    private String photos;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "处理备注")
    private String processRemark;

    @Schema(description = "费用")
    private BigDecimal cost;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
