package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.repair;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 报修分页 Request VO")
@Data
public class RentRepairPageReqVO extends PageParam {

    @Schema(description = "租约ID")
    private Long leaseId;

    @Schema(description = "状态")
    private Integer status;

}
