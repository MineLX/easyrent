package cn.iocoder.yudao.module.rent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RentUtilityBillStatusEnum {

    UNPAID(0, "待支付"),
    PAID(1, "已支付"),
    OVERDUE(2, "已逾期");

    private final Integer status;
    private final String name;

}
