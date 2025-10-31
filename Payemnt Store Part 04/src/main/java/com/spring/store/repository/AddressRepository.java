package com.spring.store.repository;

import com.spring.store.model.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address,Integer> {
//    void save(Address address);
}
