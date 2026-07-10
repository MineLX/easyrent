package cn.iocoder.yudao.module.rent.dal.dataobject.application;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

@TableName("rent_application")
@KeySequence("rent_application_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RentApplicationDO extends BaseDO {

    @TableId
    private Long id;

    private Long houseId;

    private Long landlordId;

    @TableField("renter_id")
    private Long renterId;

    private String content;

    private LocalDateTime expectedStartDate;

    private Integer expectedLeaseTerm;

    private Integer status;

    private String remark;

}
