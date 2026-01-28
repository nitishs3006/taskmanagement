package com.bison.taskmanagementapp.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bison.taskmanagementapp.dto.TaskRequestDTO;
import com.bison.taskmanagementapp.dto.TaskResponseDTO;
import com.bison.taskmanagementapp.service.TaskService;

@RestController
public class TaskController {
	
	@Autowired
	TaskService ts;

	@GetMapping("/")
	public String Home() {
		return "Home";
	}
	
	@PostMapping("/addtask")
	public void CreateTask(@RequestBody TaskRequestDTO treq) {
		ts.addTask(treq);
	}
	
	@GetMapping("/gettask/{id}")
	public TaskResponseDTO ReadTaskbyID(@PathVariable Long id) {
		return ts.getTaskbyID(id);
	}
	
	@GetMapping("/gettask-all")
	public Page<TaskResponseDTO> getAllTask(
			@RequestParam(defaultValue = "0") int page, 
			@RequestParam(defaultValue = "10") int size, 
			@RequestParam(defaultValue = "taskid") String sortBy, 
			@RequestParam(defaultValue = "asc") String direction){
		Sort sort = direction.equalsIgnoreCase("desc")?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
		
		Pageable pageable = PageRequest.of(page, size,sort);
		return ts.getAllTask(pageable);
		
	}
	
	@PutMapping("/updatetask/{id}")
	public void UpdateTask(@PathVariable Long id,@RequestBody TaskRequestDTO treq) {
		ts.modifyTask(id, treq);
	}
	
	@PatchMapping("/updatetask-status/{id}")
	public void UpdateTaskStatus(@PathVariable Long id, Boolean status) {
		ts.modifyStatus(id, status);
	}
	
	@PatchMapping("/updatetask-user/{id}")
	public void UpdateUser(@PathVariable Long taskid, Long userid) {
		ts.modifyUser(taskid, userid);
	}
	
	@DeleteMapping("/deletetask/{id}")
	public void Delete(@PathVariable Long taskid) {
		ts.remove(taskid);
	}

}
