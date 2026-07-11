package cn.iocoder.yudao.module.rent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RentLeaseStatusEnum {

    WAIT_SIGN(0, "待签约"),
    RENTING(1, "租赁中"),
    WAIT_RETURN(2, "待退租"),
    RETURNED(3, "已退租"),
    TERMINATED(4, "已终止");

    private final Integer status;
    private final String name;

}
