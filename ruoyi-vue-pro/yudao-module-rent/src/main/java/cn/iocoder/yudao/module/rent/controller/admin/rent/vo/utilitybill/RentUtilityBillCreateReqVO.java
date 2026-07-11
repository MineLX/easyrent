package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 水电费账单创建 Request VO")
@Data
public class RentUtilityBillCreateReqVO {

    @Schema(description = "租约ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "租约ID不能为空")
    private Long leaseId;

    @Schema(description = "账单类型")
    private String billType;

    @Schema(description = "上期读数")
    private BigDecimal previousReading;

    @Schema(description = "本期读数")
    private BigDecimal currentReading;

    @Schema(description = "用量")
    private BigDecimal usage;

    @Schema(description = "单价")
    private BigDecimal unitPrice;

    @Schema(description = "金额")
    private BigDecimal amount;

    @Schema(description = "账单日期")
    private LocalDateTime billDate;

    @Schema(description = "截止日期")
    private LocalDateTime dueDate;

    @Schema(description = "备注")
    private String remark;

}
