package lab.s2jh.core.security;

import lab.s2jh.module.auth.entity.User;
import lab.s2jh.module.auth.service.UserService;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.LockedAccountException;
import org.apache.shiro.authc.UnknownAccountException;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.AuthenticatingFilter;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

public class PlatformLoginFilter extends AuthenticatingFilter {

    public static final String KEY_USERNAME = "username";
    public static final String KEY_PASSWORD = "password";
    public static final String KEY_JS_CODE = "jsCode";

    public static final Integer LOGON_FAILURE_LIMIT = 3;

    private UserService userService;

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected AuthenticationToken createToken(ServletRequest servletRequest, ServletResponse servletResponse) {
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        String username = request.getParameter(KEY_USERNAME);
        String password = request.getParameter(KEY_PASSWORD);
        String jsCode = request.getParameter(KEY_JS_CODE);

        return new PlatformLoginToken(username, password, jsCode);
    }

    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        return executeLogin(request, response);
    }

    @Override
    protected boolean executeLogin(ServletRequest request, ServletResponse response) throws Exception {
        PlatformLoginToken token = (PlatformLoginToken) createToken(request, response);
        try {
            User user = userService.findByAuthUid(token.getUsername());
            if (user == null) {
                throw new UnknownAccountException();
            }

            if (user.getLogonFailureTimes() >= LOGON_FAILURE_LIMIT) {
                throw new LockedAccountException();
            }

            Subject subject = getSubject(request, response);
            subject.login(token);
            return onLoginSuccess(token, subject, request, response);
        } catch (AuthenticationException e) {
            return onLoginFailure(token, e, request, response);
        }
    }

    @Override
    protected boolean onLoginSuccess(
            AuthenticationToken token,
            Subject subject,
            ServletRequest servletRequest,
            ServletResponse servletResponse
    ) {
        PlatformLoginToken sourceUsernamePasswordToken = (PlatformLoginToken) token;
        User user = userService.findByAuthUid(sourceUsernamePasswordToken.getUsername());

        user.setLogonFailureTimes(0);
        userService.save(user);

        AuthUserDetails authUserDetails = AuthContextHolder.getAuthUserDetails();
        if (authUserDetails != null) {
            authUserDetails.setAccessToken(user.getAccessToken());
        }

        return true;
    }

    @Override
    protected boolean onLoginFailure(
            AuthenticationToken token,
            AuthenticationException e,
            ServletRequest servletRequest,
            ServletResponse servletResponse
    ) {
        return true;
    }

}
