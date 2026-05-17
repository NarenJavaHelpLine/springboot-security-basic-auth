package com.naren.java.demo.controller;

import com.naren.java.demo.Model.User;
import com.naren.java.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(("/api"))
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello Security World";
    }
}
