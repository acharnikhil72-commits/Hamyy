package com.ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.Database.User;

public interface UserRepo extends JpaRepository<User, Long> {

    User findByUsername(String username);

}
