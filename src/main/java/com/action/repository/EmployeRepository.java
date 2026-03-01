package com.action.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.action.entity.EmployerEntity;

public interface EmployeRepository extends MongoRepository<EmployerEntity, String> {

}
