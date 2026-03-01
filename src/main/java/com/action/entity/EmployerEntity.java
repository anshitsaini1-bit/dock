package com.action.entity;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection="Employerdata")
public class EmployerEntity {

	@Id
	private String id;
	private String empname;
	private List<String> skills;
	private long empphone;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getEmpname() {
		return empname;
	}
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	public List<String> getSkills() {
		return skills;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	public long getEmpphone() {
		return empphone;
	}
	public void setEmpphone(long empphone) {
		this.empphone = empphone;
	}
	
}
