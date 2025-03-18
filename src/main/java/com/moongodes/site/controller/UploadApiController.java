package com.moongodes.site.controller;


import com.moongodes.site.dtos.RunUploadDto;
import com.moongodes.site.dtos.RunsDto;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.runUpload.RunUploadEntity;
import com.moongodes.site.mapper.RunUploadMapper;
import com.moongodes.site.model.runUpload.RunUploadGameModel;
import com.moongodes.site.model.runUpload.RunUploadSiteModel;
import com.moongodes.site.repository.runUpload.RunUploadRepository;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.security.service.TokenService;
import com.moongodes.site.service.upload.RunUploadService;
import com.moongodes.site.service.upload.UploadApiService;
import com.moongodes.site.utils.UploadKeyGeneratorUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/upload")
public class UploadApiController {

    @Autowired
    private UploadKeyGeneratorUtils uploadKeyGeneratorUtils;
    @Autowired
    private RunUploadService runUploadService;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UploadApiService uploadApiService;
    @Autowired
    private RunUploadRepository runUploadRepository;
    @Autowired
    private RunUploadMapper runUploadMapper;

    @GetMapping("/client")
    private ResponseEntity<RunUploadEntity> upload(@Valid  @RequestParam("run") RunUploadDto runUploadDto){
        String jsonString = uploadApiService.toJsonString(runUploadDto.webSafeBase64());
        RunUploadGameModel runUploadGameModel = runUploadService.toRunUploadModel(jsonString);
        RunUploadEntity runUploadEntity = runUploadService.toRunUploadEntity(runUploadGameModel);

        runUploadService.persistAll(runUploadEntity);

        return ResponseEntity.ok().body(runUploadService.getRunUpload(runUploadEntity));
    }

    @GetMapping("/keygen")
    private ResponseEntity<String> generateKey(HttpServletRequest request) {
        String userToken = tokenService.recoverToken(request);
        String userName = tokenService.validateToken(userToken);
        UserEntity userEntity = userRepository.findByUserName(userName);

        if(userEntity == null) return ResponseEntity.badRequest().body("User not Found.");

        uploadApiService.createNewUploadKey(userEntity);
        userRepository.save(userEntity);

        return ResponseEntity.ok().body("key has been updated");
    }

    @PostMapping("/runs")
    private ResponseEntity<RunUploadSiteModel> recoveryRun(@RequestBody RunsDto RunsDto){

        UUID newId = UUID.fromString(RunsDto.id());

        return ResponseEntity.ok().body(runUploadMapper.toModel(runUploadRepository.findById(newId).get()));


    }

}
