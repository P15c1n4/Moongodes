package com.moongodes.site.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.runUpload.*;
import com.moongodes.site.model.runUpload.*;
import com.moongodes.site.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RunUploadMapper {

    @Autowired
    private UserRepository userRepository;

    public RunUploadEntity toEntity(RunUploadGameModel runUploadGameModel, UserEntity userEntity){

        NpcEntity npcEntity = parseToNpcEntity(runUploadGameModel.getNpc_statistics());
        NpcBuffsEntity npcBuffsEntity = parseToNpcBuffsEntity(runUploadGameModel.getNpc_statistics() , npcEntity);

        CharEntity charEntity = parseToCharEntity(runUploadGameModel.getChar_statistics(), userEntity);
        CharBuffsEntity CharBuffsEntity = parseToCharBuffsEntity(runUploadGameModel.getChar_statistics(), charEntity);

        return new RunUploadEntity(
                runUploadGameModel.getData_time(),
                charEntity,
                CharBuffsEntity,
                npcEntity,
                npcBuffsEntity,
                runUploadGameModel.getNpc_statistics().getEnrage_time(),
                runUploadGameModel.getRun_duration()
        );
    }

    public RunUploadSiteModel toModel(RunUploadEntity runUploadEntity){

        CharacterStatisticsModel characterStatisticsModel = new CharacterStatisticsModel();
        NpcStatisticsModel npcStatisticsModel = new NpcStatisticsModel();
        List<BuffModel> charBuffModel;
        List<BuffModel> npcBuffModel;
        String charBuffString = runUploadEntity.getCharBuffId().getBuffsList();
        String npcBuffString = runUploadEntity.getNpcBuffId().getBuffsList();

        var mapper = new ObjectMapper();

        try{
            charBuffModel = mapper.readValue(charBuffString, mapper.getTypeFactory().constructCollectionType(List.class, BuffModel.class));
            npcBuffModel = mapper.readValue(npcBuffString, mapper.getTypeFactory().constructCollectionType(List.class, BuffModel.class));

        } catch (JsonProcessingException e) {
            //throw new CustomJsonProcessingException("Error while trying to process the request.", HttpStatus.INTERNAL_SERVER_ERROR);
            throw new RuntimeException("Error can't convert DB RunUploadEntity return to model.\n", e);
        }

        characterStatisticsModel.setClass_id(runUploadEntity.getCharacterId().getCharacterClass());
        characterStatisticsModel.setName(runUploadEntity.getCharacterId().getName());
        characterStatisticsModel.setDamage_ps(0);
        characterStatisticsModel.setDamage_percent(0);
        characterStatisticsModel.setCritical_percent(0);
        characterStatisticsModel.setDamage_total(0);


        npcStatisticsModel.setNpc_game_id(runUploadEntity.getNpcId().getNpcGameId());
        npcStatisticsModel.setName(runUploadEntity.getNpcId().getNpcName());
        npcStatisticsModel.setEnrage_time(0);

        characterStatisticsModel.setChar_buffs(charBuffModel);
        npcStatisticsModel.setNpc_buffs(npcBuffModel);


        return new RunUploadSiteModel(
                runUploadEntity.getRunDuration(),
                runUploadEntity.getDataTime(),
                npcStatisticsModel,
                characterStatisticsModel
        );
    }

    private NpcEntity parseToNpcEntity(NpcStatisticsModel npcStatisticsModel){
            return new NpcEntity(
                    npcStatisticsModel.getName(),
                    npcStatisticsModel.getNpc_game_id()
            );
    }

    private NpcBuffsEntity parseToNpcBuffsEntity(NpcStatisticsModel npcStatisticsModel, NpcEntity npcEntity){
        String npcBuffList = toTextBuffList(npcStatisticsModel.getNpc_buffs());

        return new NpcBuffsEntity(npcBuffList, npcEntity);
    }

    private CharEntity parseToCharEntity(CharacterStatisticsModel characterStatisticsModel, UserEntity userEntity){
        String name = characterStatisticsModel.getName();
        int characterClass = characterStatisticsModel.getClass_id();

        return new CharEntity(userEntity, name, characterClass);
    }

    private CharBuffsEntity parseToCharBuffsEntity(CharacterStatisticsModel characterStatisticsModel, CharEntity charEntity){
        String npcBuffList = toTextBuffList(characterStatisticsModel.getChar_buffs());

        return new CharBuffsEntity(npcBuffList, charEntity);
    }

    private String toTextBuffList(List<BuffModel> buffModel){
        var textBuffList = new StringBuilder();
        textBuffList.append("[");

        for (int i = 0; i < buffModel.size(); i++){

            textBuffList.append(buffModel.get(i).toString());

            if(i != buffModel.size() - 1){
                textBuffList.append(",");
            }
        }

        textBuffList.append("]");

        return textBuffList.toString();

    }
}
