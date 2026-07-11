package cn.iocoder.yudao.module.rent.dal.dataobject.lease;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("rent_lease")
@KeySequence("rent_lease_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentLeaseDO extends BaseDO {

    @TableId
    private Long id;

    private Long houseId;

    private Long landlordId;

    @TableField("renter_id")
    private Long renterId;

    private Long contractId;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private BigDecimal rentAmount;

    private BigDecimal depositAmount;

    private BigDecimal totalAmount;

    private String paymentType;

    private Integer status;

    private String remarks;

}
