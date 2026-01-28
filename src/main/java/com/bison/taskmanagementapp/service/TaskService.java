package com.bison.taskmanagementapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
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
	

	public TaskService(TaskRepository trepo, UserRepository urepo) {
		super();
		this.trepo = trepo;
		this.urepo = urepo;
	}
		
	private void TREQtoTMOD(TaskRequestDTO treq, TaskModel tmod) {
		tmod.setTaskname(treq.getTaskname());
		tmod.setTaskdetails(treq.getTaskdetails());
		tmod.setCompleted(false);
		if (treq.getUserid() != null) {
	        UserModel user = urepo.findById(treq.getUserid())
	                              .orElseThrow(() -> new RuntimeException("User Not Found with ID: " + treq.getUserid()));
	        tmod.setUser(user);
	    } else {
	        throw new RuntimeException("User ID must not be null");
	    }
	}
	
	private void TMODtoTRES(TaskModel tmod, TaskResponseDTO tres) {
		tres.setTaskid(tmod.getTaskid());
		tres.setTaskname(tmod.getTaskname());
		tres.setTaskdetails(tmod.getTaskdetails());
		tres.setCompleted(tmod.getCompleted());
		UserModel user = tmod.getUser();
	    if (user != null) {
	        tres.setUserid(user.getUserid());
	    } else {
	        tres.setUserid(null);
	    }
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
	
//	public List<TaskResponseDTO> getAllTask(){
//		TaskResponseDTO tres = new TaskResponseDTO();
//		List<TaskResponseDTO> tresls = new ArrayList<>();
//		List<TaskModel> taskmodells = new ArrayList<>();
//		for(TaskModel tmod:taskmodells) {
//			TMODtoTRES(tmod,tres);
//			tresls.add(tres);
//		}
//		return tresls;
//	}
	
	public Page<TaskResponseDTO> getAllTask(Pageable pageable){
		Page<TaskModel> taskpage = trepo.findAll(pageable);
		List<TaskResponseDTO> dtoList = new ArrayList<>();
		for(TaskModel tmod:taskpage.getContent()) {
			TaskResponseDTO tres = new TaskResponseDTO();
			TMODtoTRES(tmod,tres);
			dtoList.add(tres);
		}
		return new PageImpl<>(dtoList,pageable,taskpage.getTotalElements());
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