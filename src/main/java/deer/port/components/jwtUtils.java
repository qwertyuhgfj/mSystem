package deer.port.components;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Component
public class jwtUtils {
    @Value("${jwt.secret}")
    private String secret;
    private static final long EXPIRE_TIME = 24 * 60 * 60 * 1000 ;

    // 生成 Token
    public String createToken(String username , String role) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .header().add("typ", "JWT").add("alg", "HS256").and() // 可选：设置头部
                .subject(username)            // 对应 0.9.1 的 setSubject
                .claim("role",role)
                .issuedAt(new Date())         // 对应 0.9.1 的 setIssuedAt
                .expiration(new Date(System.currentTimeMillis() + EXPIRE_TIME)) // 对应 0.9.1 的 setExpiration
                .signWith(key)               // 新版直接传入 key 对象，自动推断算法
                .compact();
    }

    // 解析并校验 Token
    public Claims parseToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser()
                .verifyWith(key) // 新版使用 verifyWith
                .build()
                .parseSignedClaims(token) // 新版方法名更语义化
                .getPayload(); // 对应之前的 getBody
    }
}
