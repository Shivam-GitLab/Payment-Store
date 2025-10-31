package com.spring.store.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tags")
@Getter
@Setter
@NoArgsConstructor
//@ToString
//@AllArgsConstructor
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long  id;

    @Column(name = "name")
    private String name;

    @ManyToMany(mappedBy = "tags")
    @ToString.Exclude
    private Set<User> users = new HashSet<>();

    public Tag(Long id,String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "\nTag{\n" +
                "  id =" + id + ",\n" +
                "  name ='" + name + "'\n" +
                '}';
    }
}