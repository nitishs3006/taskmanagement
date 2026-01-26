package com.bison.taskmanagementapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bison.taskmanagementapp.model.UserModel;

public interface UserRepository extends JpaRepository<UserModel,Long> {

	UserModel findById(UserModel userid);

}
