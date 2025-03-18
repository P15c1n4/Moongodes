package com.moongodes.site.service.upload;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.runUpload.*;
import com.moongodes.site.mapper.RunUploadMapper;
import com.moongodes.site.model.runUpload.RunUploadGameModel;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.repository.runUpload.*;
import com.moongodes.site.utils.Base64Utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RunUploadService {
    @Autowired
    private CharRepository charRepository;

    @Autowired
    private CharBuffsRepository charBuffsRepository;

    @Autowired
    private NpcRepository npcRepository;

    @Autowired
    private NpcBuffsRepository npcBuffsRepository;

    @Autowired
    private RunUploadRepository runUploadRepository;

    @Autowired
    private Base64Utils base64Utils;

    @Autowired
    private RunUploadMapper runUploadMapper;

    @Autowired
    UserRepository userRepository;

    public  RunUploadService(){

    }


    public RunUploadGameModel toRunUploadModel(String stringJson) {
        var mapper = new ObjectMapper();
        RunUploadGameModel runUploadGameModel;

        try{
            runUploadGameModel = mapper.readValue(stringJson, RunUploadGameModel.class);

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error can't convert upload JSON to model.\n", e);
        }

        return runUploadGameModel;
    }

    public RunUploadEntity toRunUploadEntity(RunUploadGameModel runUploadGameModel){
        UserEntity userEntity = userRepository.findByUploadKey(runUploadGameModel.getUpload_key())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid parameters received."));

        return runUploadMapper.toEntity(runUploadGameModel, userEntity);
    }

    @Transactional
    public void persistAll(RunUploadEntity runUploadEntity){
        //FOR MARIADB DATABASE YOU NEED CHECK IF UUID IDs EXISTS

        charRepository.save(runUploadEntity.getCharacterId());
        charBuffsRepository.save(runUploadEntity.getCharBuffId());
        npcRepository.save(runUploadEntity.getNpcId());
        npcBuffsRepository.save(runUploadEntity.getNpcBuffId());
        runUploadRepository.save(runUploadEntity);
    }

    public RunUploadEntity getRunUpload(RunUploadEntity Id){
        RunUploadEntity runUploadEntity = runUploadRepository.getReferenceById(Id.getRunId());

        runUploadEntity.getCharBuffId().getCharacterId().setUserId(null);
        runUploadEntity.getCharacterId().setUserId(null);

        return runUploadEntity;
    }

}
