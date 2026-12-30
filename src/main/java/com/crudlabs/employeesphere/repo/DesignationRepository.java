package com.crudlabs.employeesphere.repo;

import com.crudlabs.employeesphere.domain.Designation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesignationRepository extends JpaRepository<Designation, Long> {}
