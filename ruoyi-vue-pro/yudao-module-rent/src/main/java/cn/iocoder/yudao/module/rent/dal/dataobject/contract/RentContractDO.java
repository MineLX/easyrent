package cn.iocoder.yudao.module.rent.dal.dataobject.contract;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@TableName("rent_contract")
@KeySequence("rent_contract_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentContractDO extends BaseDO {

    @TableId
    private Long id;

    private Long houseId;

    private Long landlordId;

    @TableField("renter_id")
    private Long tenantId;

    private Long leaseId;

    private String contractNo;

    private String content;

    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private BigDecimal rentAmount;

    private BigDecimal depositAmount;

    private Integer status;

    private String landlordSignature;

    private LocalDateTime landlordSignTime;

    private String tenantSignature;

    private LocalDateTime tenantSignTime;

}
