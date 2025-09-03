package com.mgoscm.Portal.util;

import java.nio.file.AccessDeniedException;
import java.security.Key;
import java.util.Date;

import com.mgoscm.Portal.entity.User;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
    //secret key for TOKEN
    private static Key key = Keys.secretKeyFor(SignatureAlgorithm.HS512);

    //expiration time
    private static long expiryDuration = 60 * 60;

    //generate token: header.payload.siganture

    public String generateJwt(User user) {
        long milliTime = System.currentTimeMillis();
        long expiryTime = milliTime + expiryDuration * 1000;

        //set issuedTime and ExpiryTime in token
        Date issuedAt = new Date(milliTime);
        Date expiryAt = new Date(expiryTime);

        //claims
        Claims claim = Jwts.claims().setIssuer(user.getId().toString()).setIssuedAt(issuedAt)
                .setExpiration(expiryAt);
        //generate JWT token using claims
        return Jwts.builder()
                .setClaims(claim)
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }

    //checking token is valid or not
    public Claims verify(String authorization) throws AccessDeniedException {
        try {
            //Key key = Keys.hmacShaKeyFor(secret.getBytes());

            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(authorization)
                    .getBody();

        } catch (Exception e) {
            throw new AccessDeniedException("Sorry! ACCESS DENIED!!!!!");
        }
    }

}
