package com.crudlabs.employeesphere.repo;

import com.crudlabs.employeesphere.domain.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository<Team, Long> {}
