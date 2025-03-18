package com.moongodes.site.utils;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class Base64Utils {

    public Base64Utils(){}

    public String base64WebSafeToBase64(String base64WebSafeText){
        return base64WebSafeText.replaceAll("/", "_")
                         .replaceAll("\\+", "-");
    }

    public String decodeBase64(String base64Text){
        byte[] decodedByte = Base64.getDecoder().decode(base64Text);

        return new String(decodedByte, StandardCharsets.UTF_8);
    }


}
