package cn.iocoder.yudao.module.rent.dal.dataobject.payment;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("rent_payment")
@KeySequence("rent_payment_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentPaymentDO extends BaseDO {

    @TableId
    private Long id;

    private Long leaseId;

    private Long houseId;

    @TableField("renter_id")
    private Long renterId;

    private Long landlordId;

    private String paymentNo;

    private String paymentType;

    private BigDecimal amount;

    private Integer status;

    private String paymentMethod;

    private String transactionId;

    private LocalDateTime payTime;

    private String remark;

}
