package com.demo;

public class LoginService {
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";

    public String login(String username, String password) {
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;
        }

        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            return "TOKEN-" + System.currentTimeMillis();
        }

        return null;
    }

    /**
     * V1.1 变更：登录前增加图形验证码校验（AC-5）。
     * 验证码不通过时直接返回 null，不再比对账号密码。
     *
     * @param username       用户名
     * @param password       密码
     * @param captcha        用户输入的验证码
     * @param captchaService 验证码服务，为 null 时视为校验失败
     * @return 登录成功返回 Token，失败返回 null
     */
    public String login(String username, String password, String captcha,
                        CaptchaService captchaService) {
        if (captchaService == null || !captchaService.verify(captcha)) {
            return null;
        }
        return login(username, password);
    }
}
