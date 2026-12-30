package com.crudlabs.employeesphere.repo;

import com.crudlabs.employeesphere.domain.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Long> {}
