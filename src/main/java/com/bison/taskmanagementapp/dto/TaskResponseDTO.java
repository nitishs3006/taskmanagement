package com.bison.taskmanagementapp.dto;



public class TaskResponseDTO {
	
	private Long taskid;
	private String taskname;
	private String taskdetails;
	private Boolean completed;
	private Long userid;
	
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
	public Long getUserid() {
		return userid;
	}
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
}
