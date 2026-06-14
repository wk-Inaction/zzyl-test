package com.zzyl.entity;

import com.zzyl.base.BaseEntity;
import lombok.Data;

@Data
public class Floor extends BaseEntity {

    /**
     * 楼层名称
     */
    private String name;

    /**
     * 楼层编号
     */
    private Integer code;
}

