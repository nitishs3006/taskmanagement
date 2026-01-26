package com.bison.taskmanagementapp.dto;


public class TaskRequestDTO {
	
	private String taskname;
	private String taskdetails;
	private Long userid;
	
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
	public Long getUserid() {
		return userid;
	}
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	
	
	
	

}
