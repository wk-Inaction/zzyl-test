package com.zzyl.test;

import cn.hutool.crypto.digest.BCrypt;
import org.springframework.util.DigestUtils;

public class PswdTest {

    public static void main(String[] args) {
        //md5加密
        /*String md5Pswd1 = DigestUtils.md5DigestAsHex("123456".getBytes());
        String md5Pswd2 = DigestUtils.md5DigestAsHex("123456".getBytes());
        System.out.println(md5Pswd1);
        System.out.println(md5Pswd2);

        //BCrypt加密
        String hashpw1 = BCrypt.hashpw("123456", BCrypt.gensalt());
        String hashpw2 = BCrypt.hashpw("123456", BCrypt.gensalt());
        System.out.println(hashpw1);
        System.out.println(hashpw2);*/

        //验证密码是否正确
        boolean checkpw = BCrypt.checkpw("123456", "$2a$10$QPYqZUGv6w53RWOH3hU.gOc4vIOU4Uysif1e.7sQRDIU3BeQsEcZS");
        System.out.println(checkpw);

    }
}
