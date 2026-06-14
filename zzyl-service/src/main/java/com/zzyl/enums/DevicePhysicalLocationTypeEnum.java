package com.zzyl.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author itcast
 */
@Getter
@AllArgsConstructor
public enum DevicePhysicalLocationTypeEnum {

    /**
     * 楼层
     */
    ELDER(-1, "老人"),

    /**
     * 楼层
     */
    FLOOR(0, "楼层"),

    /**
     * 房间
     */
    ROOM(1, "房间"),

    /**
     * 床位
     */
    BED(2, "床位");

    /**
     * 序号值
     */
    private final Integer ordinal;

    /**
     * 描述
     */
    private final String name;
}