package cn.iocoder.yudao.module.rent.controller.admin.rent.vo.house;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 房源新增/修改 Request VO")
@Data
public class RentHouseSaveReqVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "房源名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "阳光公寓")
    @NotEmpty(message = "房源名称不能为空")
    private String houseName;

    @Schema(description = "地址", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "地址不能为空")
    private String address;

    @Schema(description = "城市")
    private String city;

    @Schema(description = "区域")
    private String district;

    @Schema(description = "街道")
    private String street;

    @Schema(description = "门牌号")
    private String houseNumber;

    @Schema(description = "房间数")
    private Integer roomCount;

    @Schema(description = "卫生间数")
    private Integer bathroomCount;

    @Schema(description = "楼层")
    private Integer floor;

    @Schema(description = "总楼层")
    private Integer totalFloor;

    @Schema(description = "面积")
    private BigDecimal area;

    @Schema(description = "房屋类型")
    private String houseType;

    @Schema(description = "装修情况")
    private String decoration;

    @Schema(description = "租金", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "租金不能为空")
    private BigDecimal rentAmount;

    @Schema(description = "付款方式")
    private String paymentType;

    @Schema(description = "租期")
    private Integer leaseTerm;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "照片")
    private String photos;

    @Schema(description = "视频")
    private String videos;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "设施")
    private String facilities;

    @Schema(description = "标签")
    private String tags;

}
