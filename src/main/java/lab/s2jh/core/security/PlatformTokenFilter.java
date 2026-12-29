package lab.s2jh.core.security;

import lab.s2jh.core.util.JsonUtils;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.interceptor.CrossDomainInterceptor;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.AuthenticatingFilter;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class PlatformTokenFilter extends AuthenticatingFilter {

    public static final String KEY_ACCESS_TOKEN = "ACCESS-TOKEN";

    @Override
    protected AuthenticationToken createToken(ServletRequest servletRequest, ServletResponse servletResponse) throws Exception {
        HttpServletRequest request = (HttpServletRequest) servletRequest;

        String accessToken = request.getHeader(KEY_ACCESS_TOKEN);
        if (StringUtils.isBlank(accessToken)) {
            accessToken = request.getParameter(KEY_ACCESS_TOKEN);
        }

        return new PlatformToken(accessToken);
    }

    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        return executeLogin(request, response);
    }

    @Override
    protected boolean executeLogin(ServletRequest request, ServletResponse response) throws Exception {
        PlatformToken token = (PlatformToken) createToken(request, response);
        try {
            Subject subject = getSubject(request, response);
            subject.login(token);
            return onLoginSuccess(token, subject, request, response);
        } catch (AuthenticationException e) {
            return onLoginFailure(token, e, request, response);
        }
    }

    @Override
    protected boolean onLoginSuccess(
            AuthenticationToken authenticationToken,
            Subject subject,
            ServletRequest request,
            ServletResponse response
    ) {
        return true;
    }

    @Override
    protected boolean onLoginFailure(
            AuthenticationToken token,
            AuthenticationException e,
            ServletRequest request,
            ServletResponse response
    ) {
        writeUnauth((HttpServletRequest) request, (HttpServletResponse) response);
        return false;
    }

    private void writeUnauth(HttpServletRequest request, HttpServletResponse response) {
        try {
            response.setHeader("Access-Control-Allow-Origin", request.getHeader("Origin"));
            response.setHeader("Access-Control-Allow-Headers", CrossDomainInterceptor.ALL_HEADERS);
            response.setHeader("Access-Control-Allow-Credentials", "true");
            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/json;charset=utf-8");
            response.getWriter().print(JsonUtils.writeValueAsString(OperationResult.buildUnauthResult()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
