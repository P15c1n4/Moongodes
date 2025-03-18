package com.moongodes.site.utils;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UploadKeyGeneratorUtils {
    Random random = new Random();

    int keySize = 8;


    public String generateNewUploadKey(){

        final String keys = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        StringBuilder newKey = new StringBuilder();

        for (int i = 0; i < keySize; i++){
            int index = random.nextInt(keys.length());
            char keyChar = keys.charAt(index);
            newKey.append(keyChar);
        }
        return newKey.toString();
    }


}



