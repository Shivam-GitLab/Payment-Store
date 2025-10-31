package com.spring.store.service;

import com.spring.store.model.Address;
import com.spring.store.repository.AddressRepository;
import org.springframework.stereotype.Service;

@Service
public class AddressService {
    AddressRepository addressRepository;

//    public Address
    public Address getAddressById(Integer id){
        return addressRepository.findById(id).orElse(null);
    }

    public void saveAddress(Address address){
        addressRepository.save(address);
    }
}
