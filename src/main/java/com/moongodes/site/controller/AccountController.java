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
@RequestMapping("/api/v1/account")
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
    public ResponseEntity<String> createAcc(@Valid @RequestBody CreateAccountDto newAccount){
        UserEntity userEntityChecked = createAccountService.validNewAccount(newAccount);

        if(userEntityChecked == null) return ResponseEntity.badRequest().body("Request body could not be read properly.");

        if (userRepository.findByUserName(userEntityChecked.getUsername()) != null)
            return ResponseEntity.badRequest().body("Invalid user name.");

        userRepository.save(userEntityChecked);
        return ResponseEntity.status(HttpStatus.CREATED).body("Success");

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginAcc(@RequestBody LoginAccountDto loginAccount){
        var authToken = new UsernamePasswordAuthenticationToken(loginAccount.userName(), loginAccount.password());
        var auth = this.authenticationManager.authenticate(authToken);
        var token = tokenService.createToken((UserEntity) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
        
    }

}
