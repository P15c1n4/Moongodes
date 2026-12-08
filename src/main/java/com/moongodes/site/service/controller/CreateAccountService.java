package com.moongodes.site.service.controller;


import com.moongodes.site.dtos.CreateAccountDto;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.role.UserRole;
import com.moongodes.site.infra.CustomIllegalArgumentException;
import com.moongodes.site.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class CreateAccountService {

    @Autowired
    private UserRepository userRepository;

    public UserEntity setUserEntityRules(CreateAccountDto createAccountDto){
        return new UserEntity(
                createAccountDto.login(),
                new BCryptPasswordEncoder().encode(createAccountDto.password()),
                UserRole.USER
        );
    }

    public void checkIfUserExists(String login) {
        if(userRepository.findByLogin(login) != null){
            throw new CustomIllegalArgumentException("Username already taken.", HttpStatus.CONFLICT);
        }
    }

    public void createAccProcess(CreateAccountDto createAccountDto){
        checkIfUserExists(createAccountDto.login());
        var userEntity = setUserEntityRules(createAccountDto);
        userRepository.save(userEntity);
    }

}
