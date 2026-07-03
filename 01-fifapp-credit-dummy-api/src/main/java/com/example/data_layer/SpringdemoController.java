package com.example.data_layer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringdemoController {
    @GetMapping("/api/hello")
    public String hello(){
        return "Helooowwww";
    }
}