package cn.iocoder.yudao.module.rent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RentHouseStatusEnum {

    DRAFT(0, "草稿"),
    WAIT_RENT(1, "待租"),
    RENTED(2, "已出租"),
    MAINTENANCE(3, "维护中"),
    DELETED(4, "已删除");

    private final Integer status;
    private final String name;

}
