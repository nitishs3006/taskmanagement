package com.bison.taskmanagementapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bison.taskmanagementapp.dto.TaskRequestDTO;
import com.bison.taskmanagementapp.dto.TaskResponseDTO;
import com.bison.taskmanagementapp.model.TaskModel;
import com.bison.taskmanagementapp.model.UserModel;
import com.bison.taskmanagementapp.repository.TaskRepository;
import com.bison.taskmanagementapp.repository.UserRepository;

@Service
public class TaskService {
	
	private TaskRepository trepo;
	private UserRepository urepo;
	
	
	
	public TaskService() {
		super();
	}

	public TaskService(TaskRepository trepo, UserRepository urepo) {
		super();
		this.trepo = trepo;
		this.urepo = urepo;
	}
		
	private void TREQtoTMOD(TaskRequestDTO treq, TaskModel tmod) {
		tmod.setTaskname(treq.getTaskname());
		tmod.setTaskdetails(treq.getTaskdetails());
		tmod.setCompleted(false);
		UserModel user = urepo.findById(treq.getUserid()).orElseThrow(()->new RuntimeException("User Not Found"));
		tmod.setUser(user);
	}
	
	private void TMODtoTRES(TaskModel tmod, TaskResponseDTO tres) {
		tres.setTaskid(tmod.getTaskid());
		tres.setTaskname(tmod.getTaskname());
		tres.setTaskdetails(tmod.getTaskdetails());
		tres.setCompleted(tmod.getCompleted());
		UserModel user = urepo.findById(tres.getUserid()).orElseThrow(()->new RuntimeException("User Not Found"));
		tres.setUserid(user.getUserid());
	}
	
	public void addTask(TaskRequestDTO treq) {
		TaskModel tmod = new TaskModel();
		TREQtoTMOD(treq,tmod);
		trepo.save(tmod);
	}
	
	public TaskResponseDTO getTaskbyID(Long ID) {
		TaskResponseDTO tres = new TaskResponseDTO();
		TaskModel tmod = trepo.findById(ID).orElseThrow(()->new RuntimeException("Task Not Found"));
		TMODtoTRES(tmod,tres);
		return tres;
	}
	
	public List<TaskResponseDTO> getAllTask(){
		TaskResponseDTO tres = new TaskResponseDTO();
		List<TaskResponseDTO> tresls = new ArrayList<>();
		List<TaskModel> taskmodells = new ArrayList<>();
		for(TaskModel tmod:taskmodells) {
			TMODtoTRES(tmod,tres);
			tresls.add(tres);
		}
		return tresls;
	}
	
	public void modifyTask(Long id,TaskRequestDTO treq) {
		TaskModel tmod = new TaskModel();
		tmod = trepo.findById(id).orElseThrow(()->new RuntimeException("Task Not Found"));
		TREQtoTMOD(treq,tmod);
		trepo.save(tmod);
	}
	
	public void modifyStatus(Long id,Boolean b) {
		TaskModel tmod = new TaskModel();
		tmod = trepo.findById(id).orElseThrow(()->new RuntimeException("Task Not Found"));
		tmod.setCompleted(b);
		trepo.save(tmod);
	}
	
	public void modifyUser(Long taskid,Long userid) {
		TaskModel tmod = new TaskModel();
		tmod = trepo.findById(taskid).orElseThrow(()->new RuntimeException("Task Not Found"));
		tmod.getUser().setUserid(userid);
		trepo.save(tmod);
	}
	
	public void remove(Long id) {
		trepo.deleteById(id);
	}

}
