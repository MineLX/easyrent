package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 报修处理 Request VO")
@Data
public class RentRepairProcessReqVO {

    @Schema(description = "报修ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "处理备注")
    private String processRemark;

    @Schema(description = "费用")
    private BigDecimal cost;

}
