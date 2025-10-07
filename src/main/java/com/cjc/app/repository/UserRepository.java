package com.cjc.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cjc.app.model.User;
@Repository
public interface UserRepository extends JpaRepository<User, Integer>
{

	User findByUserName(String username);

}
