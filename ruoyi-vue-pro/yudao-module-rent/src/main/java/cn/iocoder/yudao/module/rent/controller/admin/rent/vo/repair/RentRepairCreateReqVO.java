package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 报修创建 Request VO")
@Data
public class RentRepairCreateReqVO {

    @Schema(description = "租约ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "租约ID不能为空")
    private Long leaseId;

    @Schema(description = "报修类型")
    private String type;

    @Schema(description = "报修内容")
    private String content;

    @Schema(description = "照片")
    private String photos;

}
