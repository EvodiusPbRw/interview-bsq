package com.interview.bsq.Helper;

import com.interview.bsq.domain.model.JwtGenerateModel;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtHelper {
    @Value("${jwt.secret}")
    private String SECRET_KEY;

    @Value("${jwt.expiration}")
    private long EXPIRATION;

    public JwtGenerateModel generateToken(String grantType, String partnerId){
        Long now = System.currentTimeMillis();
        Date issuedAt = new Date(now);
        Date expiration = new Date(now + EXPIRATION);
        String type = "bearer";

        String accessToken = Jwts.builder()
                .subject(grantType)
                .claim("partnerId", partnerId)
                .issuedAt(issuedAt)
                .expiration(expiration)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY.getBytes()).compact();

        return new JwtGenerateModel(
            accessToken,
            type,
            expiration.toString()
        );
    }
}
