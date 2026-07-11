package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.application;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 申请分页 Request VO")
@Data
public class RentApplicationPageReqVO extends PageParam {

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "状态")
    private Integer status;

}
