package org.example;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {


    @Test
    public void JwtTest(){
        Map<String, Object> datamap=new HashMap<>();
        datamap.put("username","admin");
        datamap.put("password","123456");

        String jwt=Jwts.builder().signWith(SignatureAlgorithm.HS256,"bG91amlheGluZw==")
                .addClaims( datamap)
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24))
                .compact();
        System.out.println(jwt);

    }


    @Test
    public void JwtTest2(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJwYXNzd29yZCI6IjEyMzQ1NiIsInVzZXJuYW1lIjoiYWRtaW4iLCJleHAiOjE3NzQ5NDQzNDB9.C5gQ6bXS2ZfoffJk3WI67weZjqbpG4ky5tjLUSiRM3s";
        Claims claims= Jwts.parser().setSigningKey("bG91amlheGluZw==")
                .parseClaimsJws(token)
                .getBody();
        System.out.println(claims);

    }




}























