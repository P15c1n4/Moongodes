package com.moongodes.site.service.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.moongodes.site.infra.CustomJsonProcessingException;
import com.moongodes.site.model.runUpload.BuffModel;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RunMapperService {


    public RunMapperService() {
    }

    public String toTextBuffList(List<BuffModel> buffModel){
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

    public  List<BuffModel> toBuffModelList(String textBuffList){
        var mapper = new ObjectMapper();
        List<BuffModel> buffs;
        try {
            buffs = mapper.readValue(
                    textBuffList,
                    mapper.getTypeFactory().constructCollectionType(List.class, BuffModel.class));

        } catch (JsonProcessingException e) {
            throw new CustomJsonProcessingException("Error processing the requested data.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return buffs;
    }
}
