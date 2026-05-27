package com.app.ecom_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.ecom_application.model.User;

//syntax of jparepository -> JpaRepository<T, ID>  here T->Entity   ID-primary key type
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
	
	

}
