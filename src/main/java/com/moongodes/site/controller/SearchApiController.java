package com.moongodes.site.controller;

import com.moongodes.site.model.runUpload.RunSiteModel;
import com.moongodes.site.service.controller.SearchApiService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
public class SearchApiController {

    @Autowired
    private SearchApiService searchApiService;

    @GetMapping("/run/{id}")
    public ResponseEntity<RunSiteModel> recoveryRun(@NotNull @PathVariable String id){

        return ResponseEntity.ok().body(searchApiService.recoveryRunById(id));
    }

    @GetMapping("/runs/{page}")
    public ResponseEntity<List<RunSiteModel>> recoveryRuns(@Min(0) @PathVariable int page){

        return ResponseEntity.ok().body(searchApiService.recoveryRunsByPage(page));
    }

    @GetMapping("/character")
    public ResponseEntity<List<RunSiteModel>> recoveryCharacterRuns(@Valid @RequestParam("name") String name, @Valid @RequestParam("page") int page){

        return ResponseEntity.ok().body(searchApiService.recoveryRunsByCharacterName(name, page));
    }
}
