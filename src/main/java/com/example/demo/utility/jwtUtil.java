package com.example.demo.utility;

import java.nio.charset.StandardCharsets;

import java.util.Date;

import javax.crypto.SecretKey;

//import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class jwtUtil {

    String secrete = "my_secrete_key_which_should_be_longer";
    
    SecretKey key = Keys.hmacShaKeyFor(secrete.getBytes(StandardCharsets.UTF_8));


    public String generateToken(Authentication auth){
        
        String email = auth.getName();
        
        
        String token = Jwts.builder()
        .subject(email)
        .issuedAt(new Date(System.currentTimeMillis()))
        .expiration(new Date(System.currentTimeMillis()+1000*60*60))
        .signWith(key)
        .compact();
        
        return token;
    }

    public String getEmailFromToken(String token){

        Claims data = Jwts.parser().verifyWith(key)
        .build().parseSignedClaims(token).getPayload();
        return data.getSubject();
    }

    public boolean verifyToken(String token)throws Exception{

        try{
            Jwts.parser().verifyWith(key)
            .build().parseSignedClaims(token);

            return true;
        }catch(Exception e){
            throw new Exception("problem occured in token verification");
        }
    }

}
