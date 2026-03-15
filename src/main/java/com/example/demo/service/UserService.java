package com.example.demo.service;

import com.example.demo.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();
    private Long nextId = 1L;

    //Create
    public User createUser(User user){
        user.setId(nextId++);
        users.add(user);
        return user;
    }
    //Read All
    public List<User> getAllUsers(){
        return users;
    }
    //Read by Id
    public Optional<User> getUserById(Long id){
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }
    //Delte
    public boolean deleteUser(Long id){
        return users.removeIf(u -> u.getId().equals(id));
    }


}
