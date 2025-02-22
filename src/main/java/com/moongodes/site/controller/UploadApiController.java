package com.moongodes.site.controller;


import com.moongodes.site.utils.UploadKeyGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/upload")
public class UploadApiController {

    @Autowired
    UploadKeyGenerator newKeyGen;

    @GetMapping("/{json}")
    public String upload(@PathVariable("json") String json){
        return json;
    }

    @GetMapping("/keygen")
    public String generateKey() {
        return newKeyGen.generateNewUploadKey();
    }


}
