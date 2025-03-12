package com.nlbd.auth.service;

import com.nlbd.auth.db.entity.TblUser;
import io.jsonwebtoken.*;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

@Service
public class JWTService {
    private final String jwtSigningKey = "secret";

    public String extractUsername(String jwtToken) throws SignatureException, ExpiredJwtException {
        return extractClaim(jwtToken, Claims::getSubject);
    }

    public Date extractExpiration(String jwtToken) throws SignatureException, ExpiredJwtException {
        return extractClaim(jwtToken, Claims::getExpiration);
    }

    public boolean hasClaim(String jwtToken, String claimName) throws SignatureException, ExpiredJwtException {
        final Claims claims = extractAllClaims(jwtToken);
        return claims.get(claimName) != null;
    }

    private Claims extractAllClaims(String jwtToken) throws SignatureException, ExpiredJwtException {
        return Jwts.parser().setSigningKey(jwtSigningKey).parseClaimsJws(jwtToken).getBody();
    }

    private <T> T extractClaim(String jwtToken, Function<Claims, T> claimsResolver) throws SignatureException, ExpiredJwtException {
        final Claims claims = extractAllClaims(jwtToken);
        return claimsResolver.apply(claims);
    }

    private Boolean isTokenExpired(String jwtToken) {
        return extractExpiration(jwtToken).before(new Date());
    }

    public String generateToken(TblUser userDetails){
        Map<String, Object> claims = new HashMap<>();
        return generateToken(userDetails, claims);
    }

    public String generateToken(TblUser userDetails, Map<String, Object> claims){
        return createToken(claims, userDetails);
    }

    private String createToken(Map<String, Object> claims, TblUser userDetails) {
        return Jwts.builder().setClaims(claims)
                .setSubject(userDetails.getEmail())
                .claim("authorities", userDetails.getPassword())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24)))
                .signWith(SignatureAlgorithm.HS256, jwtSigningKey).compact();
    }

    public boolean isTokenValid(String jwtToken) throws SignatureException, ExpiredJwtException {
        String extractedUserName = extractUsername(jwtToken);
        return extractedUserName != null && !isTokenExpired(jwtToken);
    }
}
