package com.moongodes.site.service.controller;

import com.moongodes.site.entity.runUpload.RunsEntity;
import com.moongodes.site.mapper.RunUploadMapper;
import com.moongodes.site.model.runUpload.RunSiteModel;
import com.moongodes.site.repository.runUpload.RunsRepository;
import com.moongodes.site.service.upload.RunService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SearchApiService {

    @Autowired
    private RunsRepository runsRepository;

    @Autowired
    private RunUploadMapper runUploadMapper;

    @Autowired
    private RunService runService;

    public List<RunSiteModel> recoveryRunsByPage(int page) {
        Pageable searchPage = PageRequest.of(page, 10, Sort.by("dataTime").descending());

        return toRunSiteModelList(
                runsRepository.findAll(searchPage)
        );
    }

    public RunSiteModel recoveryRunById(String id){

        return runService.getRunUploadAsModel(id);
    }


    private List<RunSiteModel> toRunSiteModelList(Page<RunsEntity> pages){
        List<RunSiteModel> runs = new ArrayList<>();

        for(RunsEntity i : pages){
            runs.add(runUploadMapper.toRunSiteModel(i));
        }

        return runs;
    }

    public List<RunSiteModel> recoveryRunsByCharacterName(String name, int page){
        Pageable searchPage = PageRequest.of(page, 10, Sort.by("data_time").descending());

        List<RunSiteModel> runs = new ArrayList<>();
        List<RunsEntity> runsEntity = runsRepository.recoveryRunsByCharacterName(name, searchPage);
        for(RunsEntity i : runsEntity){
            runs.add(runUploadMapper.toRunSiteModel(i));
        }

        return runs;
    }
}
