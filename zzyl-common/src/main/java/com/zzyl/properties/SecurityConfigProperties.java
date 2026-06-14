package com.zzyl.properties;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 *  忽略配置及跨域
 */
@Slf4j
@Data
@ConfigurationProperties(prefix = "zzyl.framework.security")
@Configuration
public class SecurityConfigProperties {

    /**
     * 默认密码
     */
    String defaulePassword ;

    /**
     * 白名单列表
     */
    private List<String> publicAccessUrls;
    /**
     * 忽略列表
     */
    private List<String> ignoreUrl;

}
