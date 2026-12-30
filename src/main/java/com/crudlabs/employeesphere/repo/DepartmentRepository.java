package com.crudlabs.employeesphere.repo;

import com.crudlabs.employeesphere.domain.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
