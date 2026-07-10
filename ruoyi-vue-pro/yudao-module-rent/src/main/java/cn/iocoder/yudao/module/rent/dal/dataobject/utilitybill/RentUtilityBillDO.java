package cn.iocoder.yudao.module.rent.dal.dataobject.utilitybill;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("rent_utility_bill")
@KeySequence("rent_utility_bill_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentUtilityBillDO extends BaseDO {

    @TableId
    private Long id;

    private Long leaseId;

    private Long houseId;

    private Long landlordId;

    @TableField("renter_id")
    private Long renterId;

    private String billNo;

    private String billType;

    private BigDecimal previousReading;

    private BigDecimal currentReading;

    private BigDecimal usage;

    private BigDecimal unitPrice;

    private BigDecimal amount;

    private LocalDateTime billDate;

    private LocalDateTime dueDate;

    private Integer status;

    private String remark;

}
