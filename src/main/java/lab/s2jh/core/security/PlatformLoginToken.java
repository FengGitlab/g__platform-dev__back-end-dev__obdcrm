package lab.s2jh.core.security;

import lombok.Getter;
import lombok.Setter;
import org.apache.shiro.authc.AuthenticationToken;

@Getter
@Setter
public class PlatformLoginToken implements AuthenticationToken {

    private String username;
    private char[] password;
    private String jsCode;

    public PlatformLoginToken(String username, String password, String jsCode) {
        this.username = username;
        this.password = password.toCharArray();
        this.jsCode = jsCode;
    }

    @Override
    public Object getPrincipal() {
        return username;
    }

    @Override
    public Object getCredentials() {
        return password;
    }

    public String getJsCode() {
        return jsCode;
    }

}
