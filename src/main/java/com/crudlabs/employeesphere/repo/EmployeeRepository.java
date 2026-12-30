package com.crudlabs.employeesphere.repo;

import com.crudlabs.employeesphere.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}
