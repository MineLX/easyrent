package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 申请 Response VO")
@Data
public class RentApplicationRespVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "房东ID")
    private Long landlordId;

    @Schema(description = "租客ID")
    private Long renterId;

    @Schema(description = "申请内容")
    private String content;

    @Schema(description = "期望开始日期")
    private LocalDateTime expectedStartDate;

    @Schema(description = "期望租期")
    private Integer expectedLeaseTerm;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

}
