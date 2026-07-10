package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.utilitybill;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 水电费账单 Response VO")
@Data
public class RentUtilityBillRespVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "租约ID")
    private Long leaseId;

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "房东ID")
    private Long landlordId;

    @Schema(description = "租客ID")
    private Long tenantId;

    @Schema(description = "账单编号")
    private String billNo;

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

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
