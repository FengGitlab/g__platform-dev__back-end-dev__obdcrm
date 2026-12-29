package lab.s2jh.orbita.crm.service;

import com.alibaba.fastjson.JSONObject;
import lab.s2jh.core.util.HttpClientUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class WechatService {

    public static final String WX_URL = "https://api.weixin.qq.com/sns/jscode2session";

    @Value("${wx.appid}")
    private String appid;

    @Value("${wx.secret}")
    private String secret;

    public String getOpenId(String jsCode) {
        Map<String, Object> params = new HashMap<>();

        params.put("appid", appid);
        params.put("secret", secret);
        params.put("js_code", jsCode);
        params.put("grant_type", "authorization_code");

        JSONObject wxResponse = JSONObject.parseObject(HttpClientUtils.doGet(WX_URL, params));
        return wxResponse.getString("openid");
    }

}
