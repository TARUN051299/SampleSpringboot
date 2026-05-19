package samplespringboot.databaseconnections.repositorydb;

import org.springframework.data.jpa.repository.JpaRepository;
import samplespringboot.databaseconnections.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Long> {
}
