package lab.s2jh.core.security;

import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

public class PlatformTokenRealm extends AuthorizingRealm {

    private UserService userService;

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof PlatformToken;
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        PlatformToken token = (PlatformToken) authenticationToken;

        User user = userService.findByAccessToken(token.getOpenId());
        if (user == null) {
            throw new UnknownAccountException("登录信息不正确");
        }

        AuthUserDetails authUserDetails = ShiroJdbcRealm.buildAuthUserDetails(user);
        authUserDetails.setAccessToken(token.getOpenId());

        return new SimpleAuthenticationInfo(authUserDetails, token.getOpenId(), "Plarform Token Realm");
    }

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        return new SimpleAuthorizationInfo();
    }

}
