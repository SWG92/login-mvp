package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("CaptchaService 验证码服务测试（V1.1 新增）")
class CaptchaServiceTest {

    private CaptchaService captchaService;

    @BeforeEach
    void setUp() {
        captchaService = new CaptchaService();
    }

    @Test
    @DisplayName("C-1 生成验证码应为 4 位数字")
    void testGenerateReturnsFourDigits() {
        String code = captchaService.generate();
        assertNotNull(code);
        assertEquals(4, code.length());
        assertTrue(code.matches("\\d{4}"));
    }

    @Test
    @DisplayName("C-2 输入正确验证码应校验通过")
    void testVerifyCorrectCode() {
        String code = captchaService.generate();
        assertTrue(captchaService.verify(code));
    }

    @Test
    @DisplayName("C-3 输入错误验证码应校验失败")
    void testVerifyWrongCode() {
        captchaService.generate();
        assertFalse(captchaService.verify("0000"));
    }

    @Test
    @DisplayName("C-4 验证码为空或未生成时应校验失败")
    void testVerifyEmptyOrNotGenerated() {
        assertFalse(captchaService.verify(null));
        assertFalse(captchaService.verify(""));
        assertFalse(captchaService.verify("   "));
        assertFalse(captchaService.verify("1234"));
    }

    @Test
    @DisplayName("C-5 验证码超过有效期后应校验失败")
    void testVerifyExpiredCode() throws InterruptedException {
        CaptchaService shortLived = new CaptchaService(1L);
        String code = shortLived.generate();
        Thread.sleep(20L);
        assertFalse(shortLived.verify(code));
    }

    @Test
    @DisplayName("C-6 重新生成验证码后旧验证码立即失效")
    void testRegenerateInvalidatesOldCode() {
        String oldCode = captchaService.generate();
        String newCode = captchaService.generate();
        if (!oldCode.equals(newCode)) {
            assertFalse(captchaService.verify(oldCode));
        }
        assertTrue(captchaService.verify(newCode));
    }
}
