package com.moongodes.site.service.controller;

import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.infra.CustomIllegalArgumentException;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.security.service.TokenService;
import com.moongodes.site.utils.Base64Utils;
import com.moongodes.site.utils.UploadKeyGeneratorUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UploadApiService {
    @Autowired
    private TokenService tokenService;

    @Autowired
    UserRepository userRepository;

    @Autowired
    UploadKeyGeneratorUtils uploadKeyGeneratorUtils;

    @Autowired
    private Base64Utils base64Utils;

    public UploadApiService() {
    }

    public void createNewUploadKey(UserEntity userEntity){
        userEntity.setUploadKey(uploadKeyGeneratorUtils.generateNewUploadKey());
    }

    public String toJsonString(String base64Safe){
        String base64 = base64SafeToBase64(base64Safe);
        return base64toJsonString(base64);
    }

    private String base64SafeToBase64(String base64Safe){
        return base64Utils.base64WebSafeToBase64(base64Safe);
    }

    private String base64toJsonString(String base64){
        return base64Utils.decodeBase64(base64);
    }

    //GENERATE UPLOAD KEY
    public String keygenProcess(HttpServletRequest request){
        var userEntity = getUserEntityByRequest(request);

        createNewUploadKey(userEntity);

        return userRepository.save(userEntity).getUploadKey();
    }

    //RECOVERY UPLOAD KEY
    public String getUploadKeyProcess(HttpServletRequest request){
        return getUserEntityByRequest(request).getUploadKey();
    }

    //UTILS
    private UserEntity getUserEntityByRequest(HttpServletRequest request){
        String login = tokenService.recoverLoginByRequest(request);
        UserEntity userEntity = userRepository.findByLogin(login);

        if(userEntity == null) {
            throw new CustomIllegalArgumentException("User not Found.", HttpStatus.BAD_REQUEST);
        }

        return userEntity;
    }



}
