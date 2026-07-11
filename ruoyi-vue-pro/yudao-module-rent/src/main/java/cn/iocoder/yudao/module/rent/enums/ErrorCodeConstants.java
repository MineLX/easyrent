package cn.iocoder.yudao.module.rent.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {

    ErrorCode HOUSE_NOT_EXISTS = new ErrorCode(11001, "房源不存在");
    ErrorCode HOUSE_STATUS_NOT_ALLOW = new ErrorCode(11002, "房源状态不允许此操作");

    ErrorCode LEASE_NOT_EXISTS = new ErrorCode(11011, "租约不存在");
    ErrorCode LEASE_STATUS_NOT_ALLOW = new ErrorCode(11012, "租约状态不允许此操作");

    ErrorCode CONTRACT_NOT_EXISTS = new ErrorCode(11021, "合同不存在");
    ErrorCode CONTRACT_STATUS_NOT_ALLOW = new ErrorCode(11022, "合同状态不允许此操作");

    ErrorCode APPLICATION_NOT_EXISTS = new ErrorCode(11031, "申请不存在");
    ErrorCode APPLICATION_STATUS_NOT_ALLOW = new ErrorCode(11032, "申请状态不允许此操作");

    ErrorCode REPAIR_NOT_EXISTS = new ErrorCode(11041, "报修不存在");
    ErrorCode REPAIR_STATUS_NOT_ALLOW = new ErrorCode(11042, "报修状态不允许此操作");

    ErrorCode UTILITY_BILL_NOT_EXISTS = new ErrorCode(11051, "水电费账单不存在");
    ErrorCode UTILITY_BILL_STATUS_NOT_ALLOW = new ErrorCode(11052, "水电费账单状态不允许此操作");

    ErrorCode PAYMENT_NOT_EXISTS = new ErrorCode(11061, "支付记录不存在");
    ErrorCode PAYMENT_STATUS_NOT_ALLOW = new ErrorCode(11062, "支付状态不允许此操作");

}
