package com.moongodes.site.controller;

import com.moongodes.site.dtos.CreateAccountDto;
import com.moongodes.site.dtos.LoginAccountDto;
import com.moongodes.site.dtos.LoginResponseDTO;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.security.service.TokenService;
import com.moongodes.site.service.CreateAccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CreateAccountService createAccountService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private TokenService tokenService;


    @PostMapping("/create")
    public ResponseEntity createAcc(@Valid @RequestBody CreateAccountDto newAccount){

        var accountChecked = createAccountService.validNewAccount(newAccount);
        if(accountChecked == null) return ResponseEntity.badRequest().body("Request body could not be read properly.");

        if (userRepository.findByUserName(accountChecked.getUsername()) != null)
            return ResponseEntity.badRequest().body("User name already in use");

        userRepository.save(accountChecked);
        return ResponseEntity.status(HttpStatus.CREATED).build();


/*        return createAccountService.validNewAccount(newAccount)
                .map(validAccount -> {
                    var userEntity = createAccountService.toEntity(validAccount);
                    if(userRepository.findByUserName(userEntity.getUsername()) != null){
                        ResponseEntity.badRequest().build();
                    }
                    userRepository.save(userEntity);
                    return ResponseEntity.status(HttpStatus.CREATED).build();

                })
                .orElseGet(() -> ResponseEntity.badRequest().build());*/
    }

    @PostMapping("/login")
    public ResponseEntity loginAcc(@RequestBody LoginAccountDto loginAccount){
        var authToken = new UsernamePasswordAuthenticationToken(loginAccount.userName(), loginAccount.password());
        var auth = this.authenticationManager.authenticate(authToken);

        var token = tokenService.createToken((UserEntity) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

}
