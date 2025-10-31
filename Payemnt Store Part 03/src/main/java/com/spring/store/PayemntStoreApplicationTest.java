/*
package com.spring.store;

import com.spring.store.model.Address;
import com.spring.store.model.Profile;
import com.spring.store.model.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//@SpringBootApplication
public class PayemntStoreApplicationTest {
    public static void main(String[] args) {

//        SpringApplication.run(PayemntStoreApplicationTest.class, args);
*/
/*
        User user1 = new User(1L, "John 1", "sam@gmail.com 1", "password 1", null);
        User user2 = new User();
        user2.setId(2L);
        user2.setName("John 2");
        user2.setEmail("sam@gmail.com 2");
        user2.setPassword("password 2");
        System.out.println(user1);
        System.out.println(user2);
*//*


        User user3 =User.builder()
                .id(3L)
                .name("John")
                .email("sam@gmail.com")
                .password("password")
                .build();
//        System.out.println(user3);
//        Address address = new Address();
//        address.setId(1L);
//        address.setStreet("123 Main St");
//        address.setCity("New York");
//        address.setState("NY");
//        address.setZip("10001");
//        System.out.println(address);
        Address address3 = Address.builder()
                .id(user3.getId())
                .street("123 Main St")
                .city("New York")
                .state("BIHAR")
                .zip("10001")
//                .user(user1)
                .build();
        */
/*
        user3.getAddresses().add(address1);
//      user3.setAddresses(user3.getAddresses());
        address1.setUser(user3);
        *//*


        user3.addAddress(address3);

//        user3.removeAddress(address3);
//        System.out.println(user3);
//        System.out.println(address1);

//        Tag tag = new Tag("tag1");
*/
/*       user3.getTags().add(tag);
        tag.getUsers().add(user3);
        *//*


        user3.addTag(user3.getId(), "tag1");
//        System.out.println(user3);


        Profile profile = Profile.builder()
                .id(user3.getId())
                .bio("This is my bio")
                .phoneNumber("123-456-7890")
                .dateOfBirth(java.time.LocalDate.of(1990, 1, 1))
                .loyaltyPoints(100)
                .build();
        user3.setProfile(profile);
        profile.setUser(user3);
        System.out.println(user3);

    }
}
*/
