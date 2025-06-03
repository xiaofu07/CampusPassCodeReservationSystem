package com.reservation.util;

import org.bouncycastle.jcajce.provider.digest.SM3;

import java.security.MessageDigest;

public class SM3Util {
    public static String encrypt(String input) {
        try {
            MessageDigest sm3 = new SM3.Digest();
            byte[] hash = sm3.digest(input.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("SM3加密失败", e);
        }
    }
}