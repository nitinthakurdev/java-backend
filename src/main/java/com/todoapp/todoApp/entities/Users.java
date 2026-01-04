package com.todoapp.todoApp.entities;

import lombok.Data;
import lombok.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class Users {

    @Id
    private String id;
    private String name;
    @Indexed(unique = true) @NonNull
    private String email;
    @Indexed(unique = true) @NonNull
    private String username;
    private String password;

}
