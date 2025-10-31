package com.spring.store.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "user")
    @Builder.Default
    // Why because user has multiple address =>  permanent addresses , correspondence address , billing address etc
    private List<Address> addresses = new ArrayList<>();

    @Override
    public String toString() {
        return "User{\n" +
                "  id =" + id + ",\n" +
                "  name ='" + name + "',\n" +
                "  email ='" + email + "',\n" +
                "  password ='" + password + "',\n" +
                "  addresses =" + addresses + "\n" +
                "  tags =" + tags + "\n" +
                "  profile =" + profile + "\n" +
                '}';
    }

    public void addAddress(Address address){
        addresses.add(address);
        address.setUser(this);
    }

    public void removeAddress(Address address){
        addresses.remove(address);
        address.setUser(null);
    }


    @ManyToMany
    @JoinTable(
            name = "user_tags",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    @Builder.Default
    private Set<Tag> tags = new HashSet<>();
    public void addTag(Long id,String tagName){
        Tag tag = new Tag(id,tagName);
        tags.add(tag);
        tag.getUsers().add(this);
    }
    @OneToOne(mappedBy = "user")
    private Profile profile;


    @ManyToMany
    @JoinTable(
            name = "wishlist",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id"))
    private Set<Product> favoriteProducts = new HashSet<>();
}
