package samplespringboot.databaseconnections.employeeservice;

import org.springframework.stereotype.Service;
import samplespringboot.databaseconnections.entity.EmployeeEntity;
import samplespringboot.databaseconnections.repositorydb.EmployeeRepository;

import javax.crypto.Cipher;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    public EmployeeEntity create(EmployeeEntity employeeEntity){
        return employeeRepository.save(employeeEntity);
    }
    public List <EmployeeEntity> getAll(){
        return employeeRepository.findAll();
    }

    public EmployeeEntity getById(Long id){
        return employeeRepository.findById(id).orElse(null);

    }


    public EmployeeEntity update(Long id){
        EmployeeEntity emp=employeeRepository.findById(id).orElse(null);
        if(emp!=null){
            //emp.setName(employeeEntity.getName());
            //emp.setAge(employeeEntity.getAge());
            return employeeRepository.save(emp);
        }
        return null;
    }

    public void deleteById(Long id){
        employeeRepository.deleteById(id);
    }
}
