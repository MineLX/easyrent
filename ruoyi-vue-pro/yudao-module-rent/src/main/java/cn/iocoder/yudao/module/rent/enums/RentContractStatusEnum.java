package cn.iocoder.yudao.module.rent.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum RentContractStatusEnum {

    DRAFT(0, "草稿"),
    WAIT_SIGN(1, "待签署"),
    PARTIAL_SIGNED(2, "部分签署"),
    SIGNED(3, "已签署"),
    TERMINATED(4, "已终止");

    private final Integer status;
    private final String name;

}
