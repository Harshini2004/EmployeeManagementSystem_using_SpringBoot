package com.cdgn.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.model.Employee;
import com.cdgn.respository.EmployeeRespository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRespository repository;
	
	public Employee saveEmployee(Employee emp) {
		return repository.save(emp); 
	}

	public boolean existsByEmailAndPassword(String email, String password) {
		// TODO Auto-generated method stub
		return repository.existsByEmailAndPassword(email, password);
	}

	public List<Employee> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	public void deleteById(int id) {
		// TODO Auto-generated method stub
		repository.deleteById(id);
	}

	public Employee findById(int id) {
		return repository.findById(id).orElse(null);
	}

	public Employee findByEmailAndPassword(String email, String password) {
		return repository.findByEmailAndPassword(email, password).orElse(null);
	}

}
