package com.wipro.config;

import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

public class JwtConstant {

    public static final String JWT_HEADER = "Authorization";

    // Define your secret string (must be at least 32 chars for HS256)
    private static final String SECRET = "asdfghjklqwertyuiopzxcvbnmmnbvcxzpoiuytrewqlkjhgfdsa";

    // Convert the secret string into a SecretKey
    public static final SecretKey SECRET_KEY =
            Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));
}
