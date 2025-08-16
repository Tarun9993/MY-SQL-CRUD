package com.example.Crud.controller;

import com.example.Crud.model.User;
import com.example.Crud.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin("http://localhost:5173")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping("/user")
    public User newUesr(@RequestBody User user){
        return service.newUser(user);
    }
    @GetMapping("/user")
    public List<User> getAllUsers(){
        return service.getAllUsers();
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUserById(@PathVariable("id") Long id) {
        return service.getUserById(id)
                .map(ResponseEntity::ok)  // If user is found, return 200 OK with user data
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build()); // Return 404 if user not found
    }

    @PutMapping("/user/{id}")
    public Optional<User> updateUser(@RequestBody User newUser, @PathVariable("id") Long id){
    return service.updateUser(newUser,id);
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable("id") Long id){
        return service.deleteUser(id);
    }
}
