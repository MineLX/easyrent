package cn.iocoder.yudao.module.rent.dal.dataobject.repair;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;

@TableName("rent_repair")
@KeySequence("rent_repair_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentRepairDO extends BaseDO {

    @TableId
    private Long id;

    private Long leaseId;

    private Long houseId;

    @TableField("renter_id")
    private Long renterId;

    private Long landlordId;

    private String type;

    private String content;

    private String photos;

    private Integer status;

    private String processRemark;

    private BigDecimal cost;

}
