package com.bison.taskmanagementapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bison.taskmanagementapp.dto.TaskRequestDTO;
import com.bison.taskmanagementapp.dto.TaskResponseDTO;
import com.bison.taskmanagementapp.service.TaskService;

@RestController
public class TaskController {
	
	TaskService ts;
	
	public TaskController(TaskService ts) {
		super();
		this.ts = ts;
	}

	@GetMapping("/")
	public String Home() {
		return "Home";
	}
	
	@PostMapping("/addtask")
	public void createTask(@RequestBody TaskRequestDTO treq) {
		ts.addTask(treq);
	}
	
	@GetMapping("/gettask")
	public TaskResponseDTO readTaskbyID(@PathVariable Long id) {
		return ts.getTaskbyID(id);
	}
	
	@GetMapping("/getalltask")
	public List<TaskResponseDTO> readAllTask(){
		return ts.getAllTask();
	}
	
	

}
