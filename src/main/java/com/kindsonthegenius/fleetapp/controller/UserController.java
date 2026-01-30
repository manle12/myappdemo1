package com.kindsonthegenius.fleetapp.controller;


import com.kindsonthegenius.fleetapp.models.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @PostMapping("/users")
    public String addUser(@RequestBody User user) {
        System.out.println(
            "Received user: " + user.getName() + ", Age: " + user.getAge()
        );

        return "User received successfully: " + user.getName();
    }
}
