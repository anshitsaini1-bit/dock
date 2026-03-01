package com.action.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.action.entity.EmployerEntity;
import com.action.sericeImpl.EmployerSerImpl;

@RestController
@RequestMapping("emp")
public class EmployerController {

	@Autowired
	EmployerSerImpl employerSerImpl;
	
	@PostMapping("save")
	public void savempl(@RequestBody EmployerEntity employerEntity) {
		employerSerImpl.savedata(employerEntity);
	}
	
	@GetMapping("get")
	public List<EmployerEntity> findalldata() {
		
		return employerSerImpl.findAll();
		
	}
	
	
	
}
