package com.zzyl.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Data
@ConfigurationProperties(prefix = "zzyl.framework.trade.wechatpay")
public class WeChatProperties {

    private String appId; //小程序的appid
    private String mchId; //商户号
    private String mchSerialNo; //商户API证书的证书序列号
    private String privateKey; //商户私钥文件
    private String apiV3Key; //证书解密的密钥
    private String notifyUrl; //支付成功的回调地址

}
