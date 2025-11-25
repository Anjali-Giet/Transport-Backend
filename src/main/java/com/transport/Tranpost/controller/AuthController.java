package com.transport.Tranpost.controller;

import com.transport.Tranpost.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    AuthService authservice;

    @PostMapping()
    public String login(@RequestBody Map<String, String> request)
    {
        return  authservice.login(request.get("data"));
    }
}
