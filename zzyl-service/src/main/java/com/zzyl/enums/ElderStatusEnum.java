package com.zzyl.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 老人状态
 *
 * @author itcast
 */
@Getter
@AllArgsConstructor
public enum ElderStatusEnum {

    /**
     * 入住中
     */
    CHECK_IN(0, "入住中"),

    /**
     * 已退住
     */
    RETREAT(1, "已退住");

    /**
     * 序号值
     */
    private final int ordinal;

    /**
     * 描述
     */
    private final String name;
}
