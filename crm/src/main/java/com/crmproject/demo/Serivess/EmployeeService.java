package com.crmproject.demo.Serivess;




import java.util.List;

import com.crmproject.demo.Entities.Employee;
public interface EmployeeService {
    List<Employee> getAll();
    Employee getById(Long id);
    Employee add(Employee employee);
    Employee update(Long id, Employee employee);
    void delete(Long id);
}
