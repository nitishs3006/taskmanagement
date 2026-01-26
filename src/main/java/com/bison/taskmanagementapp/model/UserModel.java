package com.bison.taskmanagementapp.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="bison_user")
public class UserModel {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long userid;
	
	@Column(unique=true, nullable=false)
	private String username;
	
	@Column(unique=true)
	private String useremail;
	
	private String userpassword;
	
	@Enumerated(EnumType.STRING)
	private Role userrole;
	
	@OneToMany(mappedBy="user",cascade=CascadeType.ALL)
	private List<TaskModel> tasks;

	public UserModel() {
		super();
	}

	public UserModel(Long userid, String username, String useremail, String userpassword, Role userrole,
			List<TaskModel> tasks) {
		super();
		this.userid = userid;
		this.username = username;
		this.useremail = useremail;
		this.userpassword = userpassword;
		this.userrole = userrole;
		this.tasks = tasks;
	}

	public Long getUserid() {
		return userid;
	}

	public void setUserid(Long userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUseremail() {
		return useremail;
	}

	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}

	public String getUserpassword() {
		return userpassword;
	}

	public void setUserpassword(String userpassword) {
		this.userpassword = userpassword;
	}

	public Role getUserrole() {
		return userrole;
	}

	public void setUserrole(Role userrole) {
		this.userrole = userrole;
	}

	public List<TaskModel> getTasks() {
		return tasks;
	}

	public void setTasks(List<TaskModel> tasks) {
		this.tasks = tasks;
	}
	
	

}
