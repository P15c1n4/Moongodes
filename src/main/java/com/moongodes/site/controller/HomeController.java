package com.moongodes.site.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

@Controller
public class HomeController {

    @GetMapping("/")
    public ModelAndView index(){
        return new ModelAndView("index");
    }
    @GetMapping("/view/{id}")
    public ModelAndView view(@PathVariable String id){
        //if(id == null) return new ModelAndView("redirect:/");

        return new ModelAndView("status");
    }

    @GetMapping("/account")
    public ModelAndView accountEnterPoint(){
        return new ModelAndView("account");
    }

    @GetMapping("/account/login")
    public ModelAndView accountLogin(){
        return new ModelAndView("login");
    }

    @GetMapping("/account/create")
    public ModelAndView accountCreate(){
        return new ModelAndView("create_account");
    }

    @GetMapping("/account/settings")
    public ModelAndView myAccount(){
        return new ModelAndView("my_account");
    }
}
