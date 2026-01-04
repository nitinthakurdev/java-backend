package com.todoapp.todoApp.controllor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
public class Health {
    @GetMapping
    public String checkServer(){
        return "Server is up and running";
    }
}
