package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

@DisplayName("带验证码的登录流程测试（AC-5，V1.1 新增）")
class LoginServiceCaptchaTest {

    private LoginService loginService;
    private CaptchaService captchaService;

    @BeforeEach
    void setUp() {
        loginService = new LoginService();
        captchaService = new CaptchaService();
    }

    @Test
    @DisplayName("LC-1 验证码与凭证均正确应登录成功")
    void testLoginSuccessWithCaptcha() {
        String code = captchaService.generate();
        String token = loginService.login("admin", "password123", code, captchaService);
        assertNotNull(token);
    }

    @Test
    @DisplayName("LC-2 验证码错误应登录失败且不比对凭证")
    void testLoginFailWithWrongCaptcha() {
        captchaService.generate();
        assertNull(loginService.login("admin", "password123", "0000", captchaService));
    }

    @Test
    @DisplayName("LC-3 验证码服务缺失应登录失败")
    void testLoginFailWithNullCaptchaService() {
        assertNull(loginService.login("admin", "password123", "1234", null));
    }
}
