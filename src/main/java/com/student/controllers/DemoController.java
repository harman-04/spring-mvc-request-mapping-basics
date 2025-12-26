package com.student.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/boys")
public class DemoController {


    @ResponseBody
    @RequestMapping("/hello")
    public String helloWorld(){
        return "Hello World";
    }

    @ResponseBody
    @RequestMapping("/springmvc")
    public String welcomeMessage() {
        return "Welcome to Spring mvc (Request Mapping Annotation)";

    }
}
