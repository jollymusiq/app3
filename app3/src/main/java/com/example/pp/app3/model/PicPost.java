package com.example.pp.app3.model;

import java.util.Date;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "PicPost")
public class PicPost {

    @Id
    private String id;

    @Field(name = "title")
    private String title;

    @Field(name = "description")
    private String description;

    @Field(name = "imageUrl")
    private String imageUrl;

    @Field(name = "postOwner")
    private String postOwner;

    @Field(name = "saveDate")
    private Date saveDate;

    @Field(name = "likes")
    private int likes;

    @Field(name = "dislikes")
    private int dislikes;

    @Field(name = "isPublic")
    private boolean isPublic;

    @Field(name = "isDeleted")
    private boolean isDeleted;

    @Field(name = "isReported")
    private boolean isReported;

    @Field(name = "comments")
    private int comments;

    @Field(name = "saves")
    private int saves;

    @Field(name = "createdAt")
    private Date createdAt;

    @Field(name = "updatedAt")
    private Date updatedAt;

    @Field(name = "isEvent")
    private boolean isEvent;
}