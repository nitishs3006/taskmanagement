package com.bison.taskmanagementapp.dto;

import com.bison.taskmanagementapp.model.UserModel;

public class TaskRequestDTO {
	
	private String taskname;
	private String taskdetails;
	private UserModel userid;
	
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
	public UserModel getUserid() {
		return userid;
	}
	public void setUserid(UserModel userid) {
		this.userid = userid;
	}
	
	

}
