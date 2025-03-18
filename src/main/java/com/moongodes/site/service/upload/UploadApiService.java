package com.moongodes.site.service.upload;

import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.utils.Base64Utils;
import com.moongodes.site.utils.UploadKeyGeneratorUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UploadApiService {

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

}
