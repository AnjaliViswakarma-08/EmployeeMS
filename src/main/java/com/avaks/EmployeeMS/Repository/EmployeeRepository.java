package com.avaks.EmployeeMS.Repository;

import java.util.List;

//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.avaks.EmployeeMS.Entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

	//@Query("select e from Employee e where e.name= :name")
	List<Employee> findByName(String name);
	
}
