package com.demo;

import java.util.Random;

/**
 * 图形验证码服务（需求变更 V1.1 新增）。
 * 职责：生成 4 位数字验证码，并提供校验能力。
 */
public class CaptchaService {

    private static final int LOWER_BOUND = 1000;
    private static final int RANGE = 9000;

    private final Random random = new Random();
    private String currentCode;

    /**
     * 生成新的验证码并作为当前有效验证码保存。
     *
     * @return 4 位数字验证码
     */
    public String generate() {
        currentCode = String.valueOf(LOWER_BOUND + random.nextInt(RANGE));
        return currentCode;
    }

    /**
     * 校验用户输入是否与当前验证码一致。
     * 空值、空白、未生成验证码均视为校验失败（AC-5）。
     *
     * @param input 用户输入的验证码
     * @return 一致返回 true，否则 false
     */
    public boolean verify(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        return currentCode != null && currentCode.equals(input.trim());
    }
}
