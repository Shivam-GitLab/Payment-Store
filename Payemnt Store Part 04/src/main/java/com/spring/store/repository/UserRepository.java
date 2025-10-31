package com.spring.store.repository;

import com.spring.store.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.Repository;

/*public interface UserRepository extends JpaRepository<User,Long> {
}*/
public interface UserRepository extends CrudRepository<User,Long> {

}