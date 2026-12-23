package com.example.task.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TaskController {

    @GetMapping("/hello")
    public Map<String, Object> hello() {

        Map<String, Object> result = new HashMap<>();

        result.put("code", 200);
        result.put("message", "Hello AI Agent");

        return result;
    }
}