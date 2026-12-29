package lab.s2jh.orbita.crm.web.rest;

import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.service.WechatService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rest/wechat")
public class WechatRestController {

    @Autowired
    private WechatService wechatService;

    @Autowired
    private UserService userService;

    @GetMapping("validate-js-code")
    public OperationResult openId(@RequestParam String jsCode) {
        String openId = wechatService.getOpenId(jsCode);
        if (StringUtils.isBlank(openId)) {
            return OperationResult.buildFailureResult("错误的jsCode");
        }

        if (userService.findByAccessToken(openId) == null) {
            return OperationResult.buildFailureResult("请先登录");
        }

        return OperationResult.buildSuccessResult(openId);
    }

}
