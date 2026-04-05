package com.avaks.EmployeeMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.avaks.EmployeeMS.Entity.Employee;
import com.avaks.EmployeeMS.Service.EmployeeService;

@RestController @RequestMapping("employee/")
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	
	@PostMapping("save")
	public Employee saveEmployee(@RequestBody Employee e)
	{
		return service.saveEmployee(e);
	}
	@GetMapping("findById/{id}")
	public  Employee getById(@PathVariable int id)
	{
		return service.getEmpById(id);
	}
	@GetMapping("findById") // employee?id=1&name="Anjali"
	public  Employee getById2(@RequestParam int id)
	{
		return service.getEmpById(id);
	}
	@GetMapping("findByName/{name}")
	public List<Employee> getByName(@PathVariable String name) 
	{
		return service.getEmpByName(name);
	}
	@GetMapping("findByName")
	public List<Employee> getByName2(@RequestParam String name)
	{
		return service.getEmpByName(name);
	}
	@GetMapping("findAllEmployee")
	public List<Employee> findEmployee()
	{
		return service.findAllEmployee();
	}
	@DeleteMapping("delete/id/{id}")
	public String deleteEmpById(@PathVariable int id)
	{
		return service.deleteById(id);
	}
	@PutMapping("update/{id}")
	public Employee updateEmp(@PathVariable int id, @RequestBody Employee ne) 
	{
		return service.updateEmployee(id, ne);
	}
	
}
