package com.ecommerce.Service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ecommerce.Database.User;
import com.ecommerce.Database.UserPrinciple;
import com.ecommerce.Exception.User_not_found;
import com.ecommerce.Repository.UserRepo;

@Service
public class MyUserdetailservice implements UserDetailsService {

    private final UserRepo userRepo;

    public MyUserdetailservice(UserRepo userRepo) {

        this.userRepo = userRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepo.findByUsername(username);
        if (user == null) {
            throw new User_not_found(user);
        }

        return new UserPrinciple(user);
    }
}
