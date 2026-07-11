package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.payment;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 支付分页 Request VO")
@Data
public class RentPaymentPageReqVO extends PageParam {

    @Schema(description = "租约ID")
    private Long leaseId;

    @Schema(description = "支付类型")
    private String paymentType;

    @Schema(description = "状态")
    private Integer status;

}
