package com.moongodes.site.service;


import com.moongodes.site.dtos.CreateAccountDto;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.UserRole;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Optional;
import java.util.UUID;

@Service
public class CreateAccountService {

    //Esse metodo só existe porque MariaDB não permite geração de UUID automaticamente.
    public UserEntity validNewAccount(CreateAccountDto newAccount){

        if(newAccount == null ||
            newAccount.userName().isBlank() ||
            newAccount.password().isBlank() ||
            newAccount.userName().isEmpty() ||
            newAccount.password().isEmpty()
        ){
            return null;

        }

        return toEntityAndSetRules(newAccount);
    }


    public UserEntity toEntityAndSetRules(CreateAccountDto newAccount){
        UserEntity userEntity = new UserEntity();

        BeanUtils.copyProperties(newAccount, userEntity);

        userEntity.setUserId(UUID.randomUUID());
        userEntity.setActive(false);
        userEntity.setRole(UserRole.USER);
        userEntity.setUploadKey("");
        userEntity.setUserName(newAccount.userName());
        userEntity.setPassword(
                new BCryptPasswordEncoder().encode(newAccount.password()
                ));

        return userEntity;
    }

}
