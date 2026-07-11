package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 合同 Response VO")
@Data
public class RentContractRespVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "房东ID")
    private Long landlordId;

    @Schema(description = "租客ID")
    private Long renterId;

    @Schema(description = "租约ID")
    private Long leaseId;

    @Schema(description = "合同编号")
    private String contractNo;

    @Schema(description = "合同内容")
    private String content;

    @Schema(description = "开始日期")
    private LocalDateTime startDate;

    @Schema(description = "结束日期")
    private LocalDateTime endDate;

    @Schema(description = "租金")
    private BigDecimal rentAmount;

    @Schema(description = "押金")
    private BigDecimal depositAmount;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "房东签名")
    private String landlordSignature;

    @Schema(description = "房东签署时间")
    private LocalDateTime landlordSignTime;

    @Schema(description = "租客签名")
    private String tenantSignature;

    @Schema(description = "租客签署时间")
    private LocalDateTime tenantSignTime;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
