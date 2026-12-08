package com.moongodes.site.controller;

import com.moongodes.site.dtos.RunUploadDto;
import com.moongodes.site.model.runUpload.RunSiteModel;
import com.moongodes.site.service.upload.RunService;
import com.moongodes.site.service.controller.UploadApiService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/upload")
public class UploadApiController {

    @Autowired
    private RunService runService;
    @Autowired
    private UploadApiService uploadApiService;

    @GetMapping("/client")
    private ResponseEntity<RunSiteModel> uploadFromClient(@Valid  @RequestParam("run") RunUploadDto runUploadDto){
        String jsonString = uploadApiService.toJsonString(runUploadDto.webSafeBase64());
        runService.uploadRunProcess(jsonString);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/keygen")
    private ResponseEntity<String> generateKey(HttpServletRequest request) {
        String uploadKey = uploadApiService.keygenProcess(request);

        return ResponseEntity.ok().body(uploadKey);
    }

    @PostMapping("/key")
    private ResponseEntity<String> getKey(HttpServletRequest request) {
        String uploadKey = uploadApiService.getUploadKeyProcess(request);

        return ResponseEntity.ok().body(uploadKey);
    }
}
