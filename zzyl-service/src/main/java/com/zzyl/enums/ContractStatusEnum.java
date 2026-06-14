package com.zzyl.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 合同状态枚举
 *
 * @author itcast
 */
@Getter
@AllArgsConstructor
public enum ContractStatusEnum {

    /**
     * 未生效
     */
    PENDING_EFFECTIVE(0, "未生效"),

    /**
     * 生效中
     */
    EFFECTIVE(1, "生效中"),

    /**
     * 已过期
     */
    EXPIRED(2, "已过期"),

    /**
     * 已失效
     */
    UN_EFFECTIVE(3, "已失效");

    /**
     * 序号值
     */
    private final Integer ordinal;

    /**
     * 描述
     */
    private final String name;
}
