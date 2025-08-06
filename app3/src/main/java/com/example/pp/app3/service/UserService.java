package com.example.pp.app3.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.example.pp.app3.model.User;
import com.example.pp.app3.repository.UserRepository;
import com.example.pp.app3.service.impl.UserServiceImpl;

@Service
public class UserService extends UserServiceImpl{
    @Autowired 
    private UserRepository userRepository;
    
    public User changePassword(User password) {
        return userRepository.save(password);
    }
    
    public User createUser(User user) {
        return userRepository.save(user);
    }
    @Override
    public User getUserById(String id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElse(null);
    }
    @Override
    public User updateUser(User user) {
        return userRepository.save(user);
    }
    
    public void deleteUserById(String id) {
        userRepository.deleteById(id);
    }
    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }
    @Override
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    @Override
    public User getUserByAge(String age) {
        return userRepository.findByAge(age);
    }
    
    @Override
    public List<User> getUserByCountry(String country) {
        return userRepository.findByCountry(country);
    }
    
    @Override
    public List<User> getUserByFirstname(String firstname) {
        return userRepository.findByFirstname(firstname);
    }
    
    @Override
    public List<User> getUserByLastname(String lastname) {
        return userRepository.findByLastname(lastname);
    }
    
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public UserDetails loadUserByUsernameOrEmail(String username, String email) {
        User user = userRepository.findByUsernameOrEmail(username, email);
        if (user != null) {
            return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles("USER")
                .build();
        }
        return null;
    }
    public User getUserByUsernameOrEmail(String username, String email) {
        return userRepository.findByUsernameOrEmail(username, email);
    }
    public List<User> getUsersByUsername(String username) {
        return userRepository.findByUsernameContainingIgnoreCase(username);
    }
    public List<User> getAllUsers(String username, String email, String id, String firstname, String lastname, String age, String country) {
        return userRepository.findAllUsers(username, email, id, firstname, lastname, age, country);
    }
    public List<User> getUsersByUsernameOrEmail(String username, String email) {
        return userRepository.findAllByUsernameOrEmail(username, email);
    }
    public List<User> getUsersById(String id) {
        return userRepository.findAllUsers(null, null, id, null, null, null, null);
    }
    public List<User> getUsersByFirstname(String firstname) {
        return userRepository.findByFirstname(firstname);
    }
    public List<User> getUsersByLastname(String lastname) {
        return userRepository.findByLastname(lastname);
    }
    public List<User> getUsersByAge(Integer age) {
        return userRepository.findAllByAge(age);
    }
}