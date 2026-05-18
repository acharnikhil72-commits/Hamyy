package com.ecommerce.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.Database.User;
import com.ecommerce.Service.C_Service;

@RestController
public class Security_controller {

    public final C_Service c_service;

    public Security_controller(C_Service c_service) {
        this.c_service = c_service;
    }

    @PostMapping("/register")
    public User Register(@RequestBody User user) {
        return c_service.Register(user);
    }

    @GetMapping("/login")
    public User Login(@RequestBody User user) {

        return c_service.verify(user);
    }
}
