package com.bison.taskmanagementapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bison.taskmanagementapp.model.TaskModel;

public interface TaskRepository extends JpaRepository<TaskModel,Long> {

}