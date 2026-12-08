package com.moongodes.site.mapper;

import com.moongodes.site.entity.UserEntity;
import com.moongodes.site.entity.runUpload.BuffsEntity;
import com.moongodes.site.entity.runUpload.CharacterEntity;
import com.moongodes.site.entity.runUpload.NpcEntity;
import com.moongodes.site.entity.runUpload.RunsEntity;
import com.moongodes.site.model.runUpload.*;
import com.moongodes.site.repository.UserRepository;
import com.moongodes.site.service.mapper.RunMapperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RunUploadMapper {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RunMapperService runMapperService;

    public RunsEntity toRunsEntity(RunGameModel runGameModel, UserEntity userEntity){

        CharacterEntity characterEntity = toCharacterEntity(runGameModel.getChar_statistics(), userEntity);
        NpcEntity npcEntity = toNpcEntity(runGameModel.getNpc_statistics());

        return new RunsEntity(
                runGameModel.getUpload_key(),
                runGameModel.getRun_duration(),
                characterEntity,
                npcEntity
        );
    }

    public RunSiteModel toRunSiteModel(RunsEntity runsEntity){

        NpcModel npcModel = toNpcModel(runsEntity.getNpcEntity());
        CharacterModel characterModel = tocharacterModel(runsEntity.getCharacterEntity());

        return new RunSiteModel(
                runsEntity.getId(),
                runsEntity.getRunDuration(),
                runsEntity.getDataTime(),
                npcModel,
                characterModel
        );

    }

    private CharacterModel tocharacterModel(CharacterEntity characterEntity){
        List<BuffModel> buffs = runMapperService.toBuffModelList(characterEntity.getBuffs().getBuffList());

        return new CharacterModel(
                characterEntity.getName(),
                characterEntity.getCharacterClass(),
                characterEntity.getDamagePS(),
                characterEntity.getCriticalPercent(),
                characterEntity.getDamageTotal(),
                characterEntity.getDamagePercent(),
                buffs
        );
    }

    private NpcModel toNpcModel(NpcEntity npcEntity){
        List<BuffModel> buffs = runMapperService.toBuffModelList(npcEntity.getBuffs().getBuffList());

        return new NpcModel(
                npcEntity.getName(),
                npcEntity.getNpcGameId(),
                npcEntity.getEnrageTime(),
                buffs
        );
    }


    //TO ENTITY
    private NpcEntity toNpcEntity(NpcModel npcModel){
        return new NpcEntity(
                npcModel.getName(),
                npcModel.getNpc_game_id(),
                npcModel.getEnrage_time(),
                toBuffsEntity(npcModel)
        );
    }

    private CharacterEntity toCharacterEntity(CharacterModel characterModel, UserEntity userEntity){

        return new CharacterEntity(
                characterModel.getName(),
                characterModel.getDamage_total(),
                characterModel.getDamage_ps(),
                characterModel.getDamage_percent(),
                characterModel.getCritical_percent(),
                characterModel.getClass_id(),
                userEntity,
                toBuffsEntity(characterModel)
        );
    }

    private BuffsEntity toBuffsEntity(CharacterModel characterModel){
        String npcBuffList = runMapperService.toTextBuffList(characterModel.getChar_buffs());

        return new BuffsEntity(npcBuffList);
    }

    private BuffsEntity toBuffsEntity(NpcModel npcModel){
        String npcBuffList = runMapperService.toTextBuffList(npcModel.getNpc_buffs());

        return new BuffsEntity(npcBuffList);
    }
}
