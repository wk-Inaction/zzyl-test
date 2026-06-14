package com.zzyl.entity;

import com.zzyl.base.BaseEntity;
import com.zzyl.enums.ElderStatusEnum;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 老人实体类
 */
@Data
public class Elder extends BaseEntity {

    /**
     * 姓名
     */
    private String name;

    /**
     * 头像
     */
    private String image;

    /**
     * 状态{@link ElderStatusEnum}
     */
    private Integer status;

    /**
     * 身份证号
     */
    private String idCardNo;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 性别，0：男，1：女，2：未知
     */
    private String sex;

    /**
     * 出生日期，格式：yyyy-MM-dd
     */
    private String birthday;

    /**
     * 家庭住址
     */
    private String address;

    /**
     * 身份证国徽面
     */
    private String idCardNationalEmblemImg;

    /**
     * 身份证人像面
     */
    private String idCardPortraitImg;

    /**
     * 床位编号
     */
    private String bedNumber;

    /**
     * 床位ID
     */
    private Long bedId;


}

