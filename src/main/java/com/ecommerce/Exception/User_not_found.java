package com.ecommerce.Exception;

import org.springframework.beans.factory.annotation.Autowired;

import com.ecommerce.Database.User;

public class User_not_found extends RuntimeException {
    @Autowired
    public User user;

    public User_not_found(User user) {
        super("User not found with this username: " + user.getUsername());

    }

}
