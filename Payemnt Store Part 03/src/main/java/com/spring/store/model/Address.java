package com.spring.store.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "addresses")
@Getter
@Setter//@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "street")
    private String street;

    @Column(name = "city")
    private String city;

    @Column(name = "zip")
    private String zip;

    @Column(name = "state")
    private String state;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @ToString.Exclude
    private User user;

    @Override
    public String toString() {
        return "\n Address{\n" +
                "  id=" + id + ",\n" +
                "  street='" + street + "',\n" +
                "  city='" + city + "',\n" +
                "  zip='" + zip + "',\n" +
                "  state='" + state + "'\n" +
                '}';
    }
}

