package com.avaks.EmployeeMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.avaks.EmployeeMS.Entity.Employee;
import com.avaks.EmployeeMS.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository repo;

	public Employee saveEmployee(Employee e)
	{
		repo.save(e);
		return e;
	}
	
	public Employee getEmpById(int  id)
	{
		return repo.findById(id).orElse(null);
	}
	public List<Employee> getEmpByName(String name)
	{
		return repo.findByName(name);
	}
	public List<Employee> findAllEmployee()
	{
		return repo.findAll();
	}
	public String deleteById(int id)
	{
		repo.deleteById(id);
		return "Deleted Employee with id :"+id;
	}
	public Employee updateEmployee(int id,Employee ne)
	{
		Employee e = getEmpById(id);
		e.setDepartment(ne.getDepartment());
		e.setName(ne.getName());
		e.setSalary(ne.getSalary());
		repo.save(e);
		return e;
	}
}
