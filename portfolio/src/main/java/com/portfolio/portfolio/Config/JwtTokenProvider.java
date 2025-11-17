package com.portfolio.portfolio.Config;

import io.jsonwebtoken.Jwts;
import jakarta.annotation.PostConstruct;
import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtTokenProvider {
    private SecretKey secretKey;
    @Value("${app.jwt-expiration-milliseconds}")
    private long jwtExpirationDate;

    @PostConstruct
    public void init(){
        this.secretKey = Jwts.SIG.HS512.key().build();
    }
    public String  generateToken(Authentication authentication){
        String username = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime()+jwtExpirationDate);

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(expireDate)
                .signWith(secretKey)
                .compact();
    }
    public String getUserName(String token){
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean validateToken(String token){
        try{
            Jwts.parser().verifyWith(secretKey).build().parse(token);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }
}
