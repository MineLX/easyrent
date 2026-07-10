package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 申请创建 Request VO")
@Data
public class RentApplicationCreateReqVO {

    @Schema(description = "房源ID", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "房源ID不能为空")
    private Long houseId;

    @Schema(description = "申请内容")
    private String content;

    @Schema(description = "期望开始日期")
    private LocalDateTime expectedStartDate;

    @Schema(description = "期望租期")
    private Integer expectedLeaseTerm;

}
