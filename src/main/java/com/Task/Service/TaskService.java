package com.Task.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task.Dao.TaskDao;
import com.Task.Entity.TaskEntity;

@Service
public class TaskService {
@Autowired
TaskDao md;
public String postAll(TaskEntity a) {
	return md.postAll(a);
}
public String get(Integer a) {
	return md.get(a);
}
}


