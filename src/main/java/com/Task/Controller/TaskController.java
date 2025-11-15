package com.Task.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task.Entity.TaskEntity;
import com.Task.Service.TaskService;

@RestController
@RequestMapping(value="/task/api")
public class TaskController {
@Autowired
TaskService ms;
@PostMapping(value="/postvalue")
public String postAll(@RequestBody TaskEntity a) {
	return ms.postAll(a);
}
@DeleteMapping(value="getvalue/{a}")
public String get(@PathVariable Integer a) {
return ms.get(a);
}
}
