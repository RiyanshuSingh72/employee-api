package com.crmproject.demo.daopkg;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crmproject.demo.Entities.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
