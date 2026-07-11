package cn.iocoder.yudao.module.rent.dal.dataobject.house;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

@TableName("rent_house")
@KeySequence("rent_house_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentHouseDO extends BaseDO {

    @TableId
    private Long id;

    private Long landlordId;

    private String houseName;

    private String address;

    private String city;

    private String district;

    private String street;

    private String houseNumber;

    private Integer roomCount;

    private Integer bathroomCount;

    private Integer floor;

    private Integer totalFloor;

    private BigDecimal area;

    private String houseType;

    private String decoration;

    private BigDecimal rentAmount;

    private String paymentType;

    private Integer leaseTerm;

    private String description;

    private String photos;

    private String videos;

    private Integer status;

    private String facilities;

    private String tags;

}
