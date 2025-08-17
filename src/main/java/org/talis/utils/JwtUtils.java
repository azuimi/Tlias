package org.talis.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {
    public static final String SECRET_KEY = "123456";
    public static final long expiration= 12*60*60*1000;
    public static String generateToken(Map<String, Object> claims) {
        return Jwts.builder().signWith(SignatureAlgorithm.HS256,SECRET_KEY)
                .setClaims(claims).
                setExpiration(new Date(System.currentTimeMillis() + expiration))
                .compact();
    }
    //如果令牌过期需要抛出异常
    public static Claims parseToken(String token) throws Exception {
        Claims claims = Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
        return claims;
    }
}
