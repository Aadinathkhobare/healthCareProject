package com.healthcare.user_service.service;

import com.healthcare.user_service.entity.User;
import com.healthcare.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User registerUser(User user){
        return  repository.save(user);

    }

  public Optional<User> getUserByUsername(String username){
        return repository.findByUsername(username);
  }

  public List<User> getAllUser(){
        return repository.findAll();
  }

  public String deleteUser(Long id){
        repository.deleteById(id);
        return "User Deleted Successfully.!"+id;
  }


    public  User updateUser(User user) {
        return repository.save(user);
    }

//    public Optional<User>  getUserById(Long id) {
//return  repository.findById(id)
//        .orElseThrow(()-> new RuntimeException("User not found"));
//
////        return repository.findById(id)
////                .orElseThrow(() -> new RuntimeException("User not found"));
//    }

    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }


}
