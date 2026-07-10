package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.contract;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 合同分页 Request VO")
@Data
public class RentContractPageReqVO extends PageParam {

    @Schema(description = "房源ID")
    private Long houseId;

    @Schema(description = "状态")
    private Integer status;

}
