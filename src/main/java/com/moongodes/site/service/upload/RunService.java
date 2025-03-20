package com.moongodes.site.service.upload;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.runUpload.*;
import com.moongodes.site.infra.CustomIllegalArgumentException;
import com.moongodes.site.mapper.RunUploadMapper;
import com.moongodes.site.model.runUpload.RunGameModel;
import com.moongodes.site.model.runUpload.RunSiteModel;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.repository.runUpload.*;
import com.moongodes.site.utils.Base64Utils;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class RunService {
    @Autowired
    private CharacterRepository characterRepository;

    @Autowired
    private BuffsRepository buffsRepository;

    @Autowired
    private NpcRepository npcRepository;

    @Autowired
    private RunsRepository runsRepository;

    @Autowired
    private Base64Utils base64Utils;

    @Autowired
    private RunUploadMapper runUploadMapper;

    @Autowired
    private UserRepository userRepository;

    public RunService(){

    }


    public RunGameModel toRunUploadModel(String stringJson) {
        var mapper = new ObjectMapper();
        RunGameModel runGameModel;

        try{
            runGameModel = mapper.readValue(stringJson, RunGameModel.class);

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error can't convert upload JSON to model.\n", e);
        }

        return runGameModel;
    }

    public RunsEntity toRunEntity(RunGameModel runGameModel){
        UserEntity userEntity = userRepository.findByUploadKey(runGameModel.getUpload_key())
                .orElseThrow(() -> new CustomIllegalArgumentException("Invalid parameters received.", HttpStatus.BAD_REQUEST));

        return runUploadMapper.toRunsEntity(runGameModel, userEntity);
    }

    @Transactional
    public void persistAll(RunsEntity runsEntity){
        //FOR MARIADB DATABASE YOU NEED CHECK IF UUID IDs EXISTS, OR YOU CAN GET SQL ERROR FOR DUPLICATE IDs

        var charBuffEntity = buffsRepository.save(runsEntity.getCharacterEntity().getBuffs());
        var npcBuffEntity = buffsRepository.save(runsEntity.getNpcEntity().getBuffs());
        var characterEntity = runsEntity.getCharacterEntity();
        characterEntity.setBuffs(charBuffEntity);

        var npcEntity = runsEntity.getNpcEntity();
        npcEntity.setBuffs(npcBuffEntity);

        characterEntity = characterRepository.save(characterEntity);
        npcEntity = npcRepository.save(npcEntity);

        runsEntity.setCharacterEntity(characterEntity);
        runsEntity.setNpcEntity(npcEntity);

        runsRepository.save(runsEntity);
    }

    public RunSiteModel getRunUploadAsModel(String id){

        RunsEntity runsEntity = runsRepository.findById(toUUID(id))
                .orElseThrow(() -> new CustomIllegalArgumentException("Could not find data using provided UUID: " + id, HttpStatus.BAD_REQUEST));

        return runUploadMapper.toRunSiteModel(runsEntity);
    }

    public RunsEntity getRunAsEntity(String id){
        return runsRepository.findById(toUUID(id))
                .orElseThrow(() -> new CustomIllegalArgumentException("Could not find data using provided UUID: " + id, HttpStatus.BAD_REQUEST));
    }

    private UUID toUUID(String stringUUID){
        UUID uuid;
        try{
            uuid = UUID.fromString(stringUUID);

        } catch (IllegalArgumentException e) {
            throw  new CustomIllegalArgumentException("Bad ID received.", HttpStatus.BAD_REQUEST);
            //throw new IllegalArgumentException("Cant convert String UUID to UUID in getRunUpload: \n" + e);
        }
        return uuid;
    }

    public void uploadRunProcess(String jsonString){
        RunGameModel runGameModel = toRunUploadModel(jsonString);
        RunsEntity RunsEntity = toRunEntity(runGameModel);
        persistAll(RunsEntity);
    }

}
