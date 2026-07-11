package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 支付创建 Request VO")
@Data
public class RentPaymentCreateReqVO {

    @Schema(description = "租约ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "租约ID不能为空")
    private Long leaseId;

    @Schema(description = "支付类型")
    private String paymentType;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "支付方式")
    private String paymentMethod;

    @Schema(description = "备注")
    private String remark;

}
