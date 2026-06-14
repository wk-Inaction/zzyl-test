package com.zzyl.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 护理任务状态
 *
 * @author itcast
 */
@Getter
@AllArgsConstructor
public enum NursingTaskStatusEnum {

    /**
     * 待执行
     */
    WAITING(1, "待执行"),

    /**
     * 已执行
     */
    COMPLETED(2, "已执行"),

    /**
     * 已关闭
     */
    CLOSED(3, "已关闭");

    /**
     * 序号值
     */
    private final int ordinal;

    /**
     * 描述
     */
    private final String name;
}
