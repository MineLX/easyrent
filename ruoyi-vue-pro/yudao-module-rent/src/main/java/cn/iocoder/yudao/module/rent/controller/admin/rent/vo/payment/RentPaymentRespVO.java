package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 支付 Response VO")
@Data
public class RentPaymentRespVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "租约ID")
    private Long leaseId;

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "租客ID")
    private Long tenantId;

    @Schema(description = "房东ID")
    private Long landlordId;

    @Schema(description = "支付单号")
    private String paymentNo;

    @Schema(description = "支付类型")
    private String paymentType;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "支付方式")
    private String paymentMethod;

    @Schema(description = "交易号")
    private String transactionId;

    @Schema(description = "支付时间")
    private LocalDateTime payTime;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
