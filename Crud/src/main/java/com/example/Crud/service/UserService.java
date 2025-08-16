package com.example.Crud.service;

import com.example.Crud.model.User;
import com.example.Crud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User newUser(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return repo.findById(id);
    }

    public Optional<User> updateUser(User newUser, Long id) {
    return repo.findById(id)
            .map(user -> {
                user.setUsername(newUser.getUsername());
                user.setName(newUser.getName());
                user.setEmail(newUser.getEmail());
                user.setPassword(newUser.getPassword());
                return repo.save(user);
            });
    }

    public String deleteUser(Long id) {
        if(!repo.existsById(id)){
            return "User Not Found";
        }
        repo.deleteById(id);
        return "Successfully Deletd.!";
    }
}
