package lab.s2jh.core.security;

import lab.s2jh.core.util.DateUtils;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import lab.s2jh.orbita.crm.service.WechatService;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

import java.util.Date;

public class PlatformLoginRealm extends AuthorizingRealm {

    private UserService userService;
    private PasswordService passwordService;
    private WechatService wechatService;

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public void setPasswordService(PasswordService passwordService) {
        this.passwordService = passwordService;
    }

    public void setWechatService(WechatService wechatService) {
        this.wechatService = wechatService;
    }

    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof PlatformLoginToken;
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        PlatformLoginToken token = (PlatformLoginToken) authenticationToken;

        String username = token.getUsername();

        User user = userService.findByAuthUid(username);
        if (user == null) {
            throw new UnknownAccountException();
        }

        token.setPassword(passwordService.entryptPassword(String.valueOf(token.getPassword()), user.getAuthGuid()).toCharArray());

        String openId = wechatService.getOpenId(token.getJsCode());
        if (StringUtils.isBlank(openId)) {
            throw new UnknownAccountException();
        }

        user.setAccessToken(openId);
        userService.save(user);

        AuthUserDetails authUserDetails = buildAuthUserDetails(user);
        authUserDetails.setAccessToken(openId);

        return new SimpleAuthenticationInfo(authUserDetails, user.getPassword(), "Platform Login Realm");
    }


    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        return new SimpleAuthorizationInfo();
    }

    private AuthUserDetails buildAuthUserDetails(User user) {
        //状态校验
        if (Boolean.FALSE.equals(user.getAccountNonLocked())) {
            throw new LockedAccountException("账号已锁定停用");
        }

        Date accountExpireTime = user.getAccountExpireTime();
        if (accountExpireTime != null && accountExpireTime.before(DateUtils.currentDate())) {
            throw new DisabledAccountException("账号已到期停用");
        }

        //构造权限框架认证用户信息对象
        AuthUserDetails authUserDetails = new AuthUserDetails();
        authUserDetails.setAuthGuid(user.getAuthGuid());
        authUserDetails.setAuthType(user.getAuthType());
        authUserDetails.setAuthUid(user.getAuthUid());
        authUserDetails.setNickName(user.getNickName());

        return authUserDetails;
    }

}
