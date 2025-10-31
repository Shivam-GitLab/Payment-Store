package com.spring.store;

import com.spring.store.model.Address;
import com.spring.store.model.Profile;
import com.spring.store.model.Tag;
import com.spring.store.model.User;
import com.spring.store.repository.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.repository.support.Repositories;

@SpringBootApplication
public class PayemntStoreApplication {
    public static void main(String[] args) {
//        SpringApplication.run(PayemntStoreApplication.class, args);
        ApplicationContext context = SpringApplication.run(PayemntStoreApplication.class, args);
        var repository = context.getBean(UserRepository.class);
//        User user = new User();
//        user.setName("John Doe");
//        user.setEmail("sam@gmail.com");
//        user.setPassword("password");
//        repository.save(user);

//        User user = User.builder()
//                .name("Shivam Jha")
//                .email("saitmshivam@gmail.com")
//                .password("Shivam Jha@2024")
//                .build();
//        repository.save(user);
//        repository.deleteById(1L);
//        repository.deleteById(2L);
//        repository.deleteById(3L);
        repository.deleteById(5L);
    }
}