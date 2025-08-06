package com.example.pp.app3.service.impl;

import org.springframework.stereotype.Service;
import com.example.pp.app3.repository.UserRepository;
import com.example.pp.app3.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl  {

    @Autowired
    private UserRepository userRepository;

    public User CreateUser(User user){
        return userRepository.save(user);
    }
    public User UpdateUser(User user){
        return userRepository.save(user);
    }
    public User DeleteUserByid(String id){
        userRepository.deleteById(id);
        return null;
    }
    public User ChangePassword(User password){
        return userRepository.save(password);
    }
   
    public User getUserById(String id){
        return userRepository.findById(id).orElse(null);
    }
    public User updateUser(User user){
        return userRepository.save(user);
    }
    public void deleteUser(String id){
        userRepository.deleteById(id);
    }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public List<User> getUserByCountry(String country){
        return userRepository.findByCountry(country);
    }
    public List<User> getUserByFirstname(String firstname){
        return userRepository.findByFirstname(firstname);
    }
    public List<User> getUserByLastname(String lastname){
        return userRepository.findByLastname(lastname);
    }
    public User saveUser(User user){
        return userRepository.save(user);
    }
    public User getUserByUsername(String username){
        return userRepository.findByUsername(username);
    }
 
    public User getUserByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public User getUserByAge(String age){
        return userRepository.findByAge(age);
    }
    public UserDetails loadUserByUsername(String indentifier) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(indentifier);
        if (user == null) throw new UsernameNotFoundException("User not found");
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), new ArrayList<>());
    }

}