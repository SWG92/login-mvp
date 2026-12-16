package com.demo;

import java.util.Random;

/**
 * 图形验证码服务（需求变更 V1.1 新增）。
 * 职责：生成 4 位数字验证码，并在有效期内提供校验能力。
 * 有效期默认 60 秒，超时后校验失败（评审意见 #1）。
 */
public class CaptchaService {

    private static final int LOWER_BOUND = 1000;
    private static final int RANGE = 9000;

    /** 默认有效期：60 秒 */
    static final long DEFAULT_TTL_MILLIS = 60_000L;

    private final Random random = new Random();
    private final long ttlMillis;

    private String currentCode;
    private long expireAt;

    public CaptchaService() {
        this(DEFAULT_TTL_MILLIS);
    }

    public CaptchaService(long ttlMillis) {
        this.ttlMillis = ttlMillis;
    }

    /**
     * 生成新的验证码，同时刷新有效期，旧验证码立即失效。
     *
     * @return 4 位数字验证码
     */
    public String generate() {
        currentCode = String.valueOf(LOWER_BOUND + random.nextInt(RANGE));
        expireAt = System.currentTimeMillis() + ttlMillis;
        return currentCode;
    }

    /**
     * 校验用户输入是否与当前验证码一致。
     * 空值、空白、未生成、已过期均视为校验失败（AC-5）。
     *
     * @param input 用户输入的验证码
     * @return 一致且在有效期内返回 true，否则 false
     */
    public boolean verify(String input) {
        if (input == null || input.trim().isEmpty()) {
            return false;
        }
        if (currentCode == null) {
            return false;
        }
        if (System.currentTimeMillis() > expireAt) {
            return false;
        }
        return currentCode.equals(input.trim());
    }
}
