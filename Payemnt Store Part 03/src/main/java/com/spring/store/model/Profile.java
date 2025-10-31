package com.spring.store.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "bio")
    private String bio;

    @Column(name = "phoneNumber")
    private String phoneNumber;

    @Column(name = "dateOfBirth")
    private LocalDate dateOfBirth;

    @Column(name = "loyaltyPoints")
    private Integer loyaltyPoints;

    @OneToOne
    @JoinColumn(name = "id")
    @MapsId
    @ToString.Exclude
    private User user;

    @Override
    public String toString() {
        return "Profile{\n" +
                "  id =" + id + ",\n" +
                "  bio ='" + bio + "',\n" +
                "  phoneNumber ='" + phoneNumber + "',\n" +
                "  dateOfBirth =" + dateOfBirth + ",\n" +
                "  loyaltyPoints =" + loyaltyPoints + "\n" +
                "  userId =" + user.getName() + "\n" +
                '}';
    }

}
