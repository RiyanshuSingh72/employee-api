package com.crmproject.demo.srvicesimpl;





import org.springframework.stereotype.Service;

import com.crmproject.demo.Entities.Employee;
import com.crmproject.demo.Serivess.EmployeeService;
import com.crmproject.demo.daopkg.EmployeeRepository;

import java.util.List;

@Service
public  class EmployeeServiceImpl implements EmployeeService {

	 private final EmployeeRepository repo;

	    public EmployeeServiceImpl(EmployeeRepository repo) {
	        this.repo = repo;
	    }

	    @Override
	    public List<Employee> getAll() {
	        return repo.findAll();
	    }

	    @Override
	    public Employee getById(Long id) {
	        return repo.findById(id).orElse(null);
	    }

	    @Override
	    public Employee add(Employee employee) {
	        return repo.save(employee);
	    }

	    @Override
	    public Employee update(Long id, Employee employee) {
	        Employee existing = repo.findById(id).orElse(null);
	        if (existing != null) {
	            existing.setName(employee.getName());
	            existing.setEmail(employee.getEmail());
	            existing.setPhone(employee.getPhone());
	            return repo.save(existing);
	        }
	        return null;
	    }

	    @Override
	    public void delete(Long id) {
	        repo.deleteById(id);
	    }
	}
   


