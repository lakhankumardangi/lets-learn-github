package com.codingshuttle.lakhan2.module2introduction.repositories;

import com.codingshuttle.lakhan2.module2introduction.entities.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {

    Long id(Long id);
}
