package com.action.sericeImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.action.entity.EmployerEntity;
import com.action.repository.EmployeRepository;
import com.action.service.EmployerService;

@Service
public class EmployerSerImpl implements EmployerService{

	@Autowired
	EmployeRepository employeRepository;
	
	@Override
	public void savedata(EmployerEntity employerEntity) {
		employeRepository.save(employerEntity);
	}

	@Override
	public List<EmployerEntity> findAll() {
		
		return employeRepository.findAll();
	}

}
