package com.zzyl.service;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.LoginDto;
import com.zzyl.vo.UserVo;


public interface LoginService {
    /**
     * 登录接口
     * @param dto
     * @return
     */
    public ResponseResult<UserVo> login( LoginDto dto);
}
