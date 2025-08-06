package com.example.pp.app3.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.pp.app3.model.User;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    User findByUsername(String username);
    User findByEmail(String email);
    User findByAge(String age);
    List<User> findByCountry(String country);
    List<User> findByFirstname(String firstname);
    List<User> findByLastname(String lastname);
    User findByUsernameOrEmail(String username, String email);
    List<User> findAllUsers(String username, String email, String id, String firstname, String lastname, String age, String country);
    List<User> findByUsernameContainingIgnoreCase(String username);
    List<User> findByEmailContainingIgnoreCase(String email);
    List<User> findByFirstnameContainingIgnoreCase(String firstname);
    List<User> findAllByUsernameOrEmail(String username, String email);
    List<User> findAllByAge(Integer age);
}