package com.joasasewe.bankapp.service;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

import com.joasasewe.bankapp.model.User;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Service
public class JwtService {

    private final String secret;

    public JwtService(@Value("${jwt.secret}") String secret){
        this.secret = secret;
    }


    public boolean isValid(String token, UserDetails user){
        String username = extractUsername(token);
        return (username.equals(user.getUsername()) && !isTokenExpired(token));
    }

    public boolean isTokenExpired(String token){
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token){
        return getAllClaims(token, Claims::getExpiration);
    }
    public String extractUsername(String token){
        return getAllClaims(token, Claims::getSubject);
    }


   public <T> T getAllClaims(String token, Function<Claims, T> resolver){
        Claims claims = getAllClaims(token);
        return resolver.apply(claims);
   }

    public String generateWebToken(User user){
        long now =  System.currentTimeMillis();
        return Jwts.builder().
        subject(user.getUsername()).
        issuedAt(new Date(now)).
        expiration(new Date( now + 24L*60*60*1000)).signWith(getSignInKey()).
        compact();

    }

     public Claims getAllClaims(String token){
        return Jwts.
                parser().
                verifyWith(getSignInKey()).
                build().
                parseSignedClaims(token).
                getPayload();
    }

    public SecretKey getSignInKey(){
        byte[] keyBytes = Decoders.BASE64URL.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
