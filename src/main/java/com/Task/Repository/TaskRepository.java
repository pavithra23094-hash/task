package com.Task.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Task.Entity.TaskEntity;

public interface TaskRepository extends JpaRepository<TaskEntity,Integer> {

}
