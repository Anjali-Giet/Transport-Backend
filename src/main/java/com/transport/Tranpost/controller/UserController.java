package com.transport.Tranpost.controller;

import com.transport.Tranpost.dto.UserDto;
import com.transport.Tranpost.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;


    @PostMapping("/create")
    public String createUser(@RequestBody Map<String,String> request)
    {
        return userService.createUser(request.get("data"));
    }

}
