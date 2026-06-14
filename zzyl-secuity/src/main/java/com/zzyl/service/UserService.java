package com.zzyl.service;

import com.zzyl.base.PageResponse;
import com.zzyl.dto.UserDto;
import com.zzyl.vo.UserVo;

import java.util.List;

/**
 * 用户表服务类
 */
public interface UserService {

    /**
     *  多条件查询用户表分页列表
     * @param userDto 查询条件
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return Page<User>
     */
    PageResponse<UserVo> findUserPage(UserDto userDto, int pageNum, int pageSize);

    /**
     *  创建用户表
     * @param userDto 对象信息
     * @return User
     */
    UserVo createUser(UserDto userDto);

    /**
     *  修改用户表
     * @param userDto 对象信息
     * @return Boolean
     */
    Boolean updateUser(UserDto userDto);

    /**
     * 根据用户id集合删除用户
     * @param userId
     * @return
     */
    int deleteUserById(Long userId);


    /**
     * 启用或禁用用户
     * @param id
     * @param status
     */
    void isEnable(Long id, String status);


    /**
     *  多条件查询用户表列表
     * @param userDto 查询条件
     * @return: List<User>
     */
    List<UserVo> findUserList(UserDto userDto);

    /**
     * 重置密码
     * @param userId
     * @return
     */
    Boolean resetPasswords(Long userId);
}
