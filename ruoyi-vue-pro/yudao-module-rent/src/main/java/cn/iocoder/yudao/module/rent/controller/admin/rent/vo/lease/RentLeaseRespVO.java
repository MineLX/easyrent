package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.lease;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 租约 Response VO")
@Data
public class RentLeaseRespVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "房东ID")
    private Long landlordId;

    @Schema(description = "租客ID")
    private Long tenantId;

    @Schema(description = "合同ID")
    private Long contractId;

    @Schema(description = "开始日期")
    private LocalDateTime startDate;

    @Schema(description = "结束日期")
    private LocalDateTime endDate;

    @Schema(description = "租金")
    private BigDecimal rentAmount;

    @Schema(description = "押金")
    private BigDecimal depositAmount;

    @Schema(description = "总金额")
    private BigDecimal totalAmount;

    @Schema(description = "付款方式")
    private String paymentType;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
