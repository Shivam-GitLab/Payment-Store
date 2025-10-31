package com.spring.store.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class User {
    private Long id;
    private String email;
    private String password;
    private String name;

    public User(Long id, String email, String password, String name) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
    }
    @Override
    public String toString() {
        return "User {\n" +
                "  id = " + id + "\n" +
                "  email = '" + email + "'\n" +
                "  password = '" + password + "'\n" +
                "  name = '" + name + "'\n" +
                '}';
    }

}