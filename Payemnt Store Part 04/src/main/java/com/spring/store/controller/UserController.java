package com.spring.store.controller;

import com.spring.store.model.Address;
import com.spring.store.model.User;
import com.spring.store.service.AddressService;
import com.spring.store.service.UserService;
import org.hibernate.cache.spi.support.AbstractDomainDataRegion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private AddressService addressService;
    @PostMapping("create-user")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        try {
            User savedUser = userService.createUser(user);
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/add-address")
    public ResponseEntity<Address> addAddress(Address address) {
        try {
//            Address savedAddress = userService.addAddress(address);
            addressService.saveAddress(address);
            return new ResponseEntity<>(address, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }



}

