package com.example.pp.app3.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "users")
public class User {
    @Id
    private String id;
    
    @Field(name = "firstname")
    private String firstname;
    
    @Field(name = "lastname")
    private String lastname;
    
    @Field(name = "email")
    private String email;
    
    @Field(name = "username")
    private String username;
    
    @Field(name = "password")
    private String password;
    
    @Field(name = "age")
    private Integer age;
    
    @Field(name = "country")
    private String country;
    
    @Field(name = "isAuthenticated")
    private Boolean isAuthenticated;


    @Field(name = "postBucket")
    private List<String> postBucket;

    public void setVerificationToken(String token) {
        throw new UnsupportedOperationException("Unimplemented method 'setVerificationToken'");
    }
}

