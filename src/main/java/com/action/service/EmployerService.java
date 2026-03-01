package com.action.service;

import java.util.List;

import com.action.entity.EmployerEntity;

public interface EmployerService {

	
	public  void savedata(EmployerEntity employerEntity) ;
	
	public List<EmployerEntity> findAll();
		
	}
