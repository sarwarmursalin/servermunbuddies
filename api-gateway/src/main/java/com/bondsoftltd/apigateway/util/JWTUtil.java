package com.bondsoftltd.apigateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureException;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.function.Function;

@Component
public class JWTUtil {
    private String jwtSigningKey = "secret";

    public String extractUsername(String jwtToken) throws SignatureException, ExpiredJwtException {
        return extractClaim(jwtToken, Claims::getSubject);
    }

    private <T> T extractClaim(String jwtToken, Function<Claims, T> claimsResolver) throws SignatureException, ExpiredJwtException {
        final Claims claims = extractAllClaims(jwtToken);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String jwtToken) throws SignatureException, ExpiredJwtException {
        return Jwts.parser().setSigningKey(jwtSigningKey).parseClaimsJws(jwtToken).getBody();
    }

    private Boolean isTokenExpired(String jwtToken) throws SignatureException, ExpiredJwtException {
        return extractExpiration(jwtToken).before(new Date());
    }

    public Date extractExpiration(String jwtToken) throws SignatureException, ExpiredJwtException {
        return extractClaim(jwtToken, Claims::getExpiration);
    }

    public String isTokenValid(String jwtToken) throws SignatureException, ExpiredJwtException {
        String extractedUserName = extractUsername(jwtToken);
        if(extractedUserName == null){
            throw new RuntimeException("could not extract user from token");
        }
        else if(isTokenExpired(jwtToken)){
            throw new RuntimeException("token expired");
        }
        else{
            return extractedUserName;
        }
    }
}
