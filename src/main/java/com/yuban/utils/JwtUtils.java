package com.yuban.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

public class JwtUtils {

    // 从配置文件读取的 Base64 编码密钥（32字节，256位）
    // 示例值，实际应放在 application.yml 里
    private static final String SECRET_STRING = "yuban123456789012345678901234567890123456789012345678901234567890";

    // 用固定字符串生成密钥（保证每次重启都一样）
    private static final SecretKey KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());

    /**
     * 生成 JWT
     */
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setIssuedAt(new Date())                          // 签发时间
                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))  // 1小时后过期
                .addClaims(claims)                               // 自定义数据
                .signWith(KEY)                                     // 签名
                .compact();
    }

    /**
     * 解析 JWT
     */
    public static Claims parseToken(String token) throws JwtException {
        return Jwts.parserBuilder()
                .setSigningKey(KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 辅助方法：生成一把安全密钥（只运行一次，把结果存到配置文件）
    public static void printNewKey() {
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String base64 = Encoders.BASE64.encode(key.getEncoded());
        System.out.println("请把这串 Base64 存到配置文件: " + base64);
    }
}

