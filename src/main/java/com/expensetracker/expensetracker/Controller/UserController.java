package com.expensetracker.expensetracker.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.expensetracker.expensetracker.Models.User;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
public class UserController {
    
    @PutMapping("/app/saveUser")
    public User saveUserDetails(@RequestBody User user) {
        return new User();
    }
    
    @GetMapping("/app/showUser")
    public User showUserDetails() {
        return new User();
    }

    @PutMapping("/app/updateUser/{id}")
    public User updateUserDetails(@PathVariable Long id, @RequestBody User entity) {
        
        return new User();
    }

    @DeleteMapping("/app/deleteUser/{id}")
    public User deleteUser(@PathVariable Long id)
    {
        return new User();
    }
    
    
}
