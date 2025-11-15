package com.Task.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Task.Entity.TaskEntity;
import com.Task.Repository.TaskRepository;

@Repository
public class TaskDao {
@Autowired
TaskRepository mr;
public String postAll(TaskEntity a) {
	mr.save(a);
	return "Saved Successfully";
}
public String get(Integer a) {
	mr.deleteById(a);
	return "Delete Successfully";
}
}
