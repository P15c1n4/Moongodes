package com.moongodes.site.security.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.moongodes.site.entity.UserEntity;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${site.security.service.token.key}")
    private String key;

    public  String createToken(UserEntity user){

        try{
            Algorithm algorithm = Algorithm.HMAC256(key);
            String token = JWT.create()
                    .withIssuer("site-moongodes-token-api")
                    .withSubject(user.getUsername())
                    .withExpiresAt(expiresTime())
                    .sign(algorithm);

            return token;

        }catch (JWTCreationException exception){
            throw  new RuntimeException("Error when trying to generate the user's token.\n", exception);
        }
    }

    public String validateToken(String token){
        try{
            Algorithm algorithm = Algorithm.HMAC256(key);
            return JWT.require(algorithm)
                    .withIssuer("site-moongodes-token-api")
                    .build()
                    .verify(token)
                    .getSubject();

        }catch (JWTVerificationException exception){
            //throw  new RuntimeException("Error when trying to validate the user's token.\n", exception);
            return "";
        }

    }

    private Instant expiresTime(){
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

    public String recoverToken(HttpServletRequest request){
        var authHeader = request.getHeader("Authorization");
        if(authHeader == null){
            return null;
        }
        return authHeader.replace("Bearer ", "");
    }

    public String recoverLoginByRequest(HttpServletRequest request){
        String userToken = recoverToken(request);
        return validateToken(userToken);

    }

}
