package samplespringboot.controllers;

import jakarta.validation.constraints.NotNull;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import samplespringboot.inputs.Student;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class StudentAPIs {
    static @NonNull  ResponseEntity<Student> CreateStudentAPI(Student student,
                                                                  AtomicLong idGenerator,
                                                                  Map<Long,Student> students){
        Long id=idGenerator.getAndIncrement();
        Student newstudent =new Student(id,student.name(), student.age());
        students.put(id,newstudent);

        return ResponseEntity.status(HttpStatus.CREATED).body(newstudent);
    }
}
