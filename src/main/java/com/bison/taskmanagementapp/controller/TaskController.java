package com.bison.taskmanagementapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
	public void CreateTask(@RequestBody TaskRequestDTO treq) {
		ts.addTask(treq);
	}
	
	@GetMapping("/gettask")
	public TaskResponseDTO ReadTaskbyID(@PathVariable Long id) {
		return ts.getTaskbyID(id);
	}
	
	@GetMapping("/getalltask")
	public List<TaskResponseDTO> ReadAllTask(){
		return ts.getAllTask();
	}
	
	@PutMapping("/updatetask")
	public void UpdateTask(@PathVariable Long id,@RequestBody TaskRequestDTO treq) {
		ts.modifyTask(id, treq);
	}
	
	@PatchMapping("/updatetask-status")
	public void UpdateTaskStatus(@PathVariable Long id, Boolean status) {
		ts.modifyStatus(id, status);
	}
	
	@PatchMapping("/updatetask-status")
	public void UpdateUser(@PathVariable Long taskid, Long userid) {
		ts.modifyUser(taskid, userid);
	}
	
	@DeleteMapping("/deletetask")
	public void Delete(@PathVariable Long taskid) {
		ts.remove(taskid);
	}

}
