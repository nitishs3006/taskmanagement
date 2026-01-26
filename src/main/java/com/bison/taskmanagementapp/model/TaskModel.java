package com.bison.taskmanagementapp.model;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class TaskModel {
	
	private Long taskid;
	
	private String taskname;
	private String taskdetails;
	private Boolean completed;
	
	@ManyToOne
	@JoinColumn(name="user_id")
	private UserModel user;

	public TaskModel() {
		super();
	}

	public TaskModel(Long taskid, String taskname, String taskdetails, Boolean completed, UserModel user) {
		super();
		this.taskid = taskid;
		this.taskname = taskname;
		this.taskdetails = taskdetails;
		this.completed = completed;
		this.user = user;
	}

	public Long getTaskid() {
		return taskid;
	}

	public void setTaskid(Long taskid) {
		this.taskid = taskid;
	}

	public String getTaskname() {
		return taskname;
	}

	public void setTaskname(String taskname) {
		this.taskname = taskname;
	}

	public String getTaskdetails() {
		return taskdetails;
	}

	public void setTaskdetails(String taskdetails) {
		this.taskdetails = taskdetails;
	}

	public Boolean getCompleted() {
		return completed;
	}

	public void setCompleted(Boolean completed) {
		this.completed = completed;
	}

	public UserModel getUser() {
		return user;
	}

	public void setUser(UserModel user) {
		this.user = user;
	}
	
	

}
