package samplespringboot.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import samplespringboot.NTFY_url.NTFYNotification;
import samplespringboot.inputs.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import static samplespringboot.controllers.StudentAPIs.CreateStudentAPI;
import static samplespringboot.data.Constants.*;


@RestController
@RequestMapping("/api/students")
@Tag(name ="Student Management",description = "APIs for managing student informations")
public class
StudentController {



    private final Map<Long, Student> students=new ConcurrentHashMap<>();
   private final AtomicLong idGenerator =new AtomicLong(1);

   @Autowired
    NTFYNotification  ntfyNotification;

    public StudentController() {
        System.out.println("Creating Student contoller");
    }
@Operation(summary = Create_A_NEW_STUDENT, description =CREATES_A_NEW_STUDENT_RECORD_WITH_AUTO_GENERATED_ID)
    @ApiResponses(
            value={
                    @ApiResponse(
                            responseCode = STATUS_201,
                            description = STUDENT_CREATED_SUCCESFULLY,
                            content = @Content(schema = @Schema(implementation = Student.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid input",
                            content= @Content
                    )

            }
    )
    @PostMapping
    public ResponseEntity<Student> createdata(@RequestBody Student student) {

        ResponseEntity<Student>reponse= CreateStudentAPI(student,idGenerator,students);

        if(reponse.getStatusCode().equals(STATUS_201)){
            ntfyNotification.sendnotification("POST:New Student Created:"+student);



        }else ntfyNotification.sendnotification("POST:NOT Created Student:" + student);

        return reponse;


}
@Operation(summary = GET_ALL_STUDENTS,description = RETRIEVES_A_LIST_OF_ALL_STUDENT_RECORDS)
@ApiResponse(
                            responseCode = STATUS_200,
                            description = " Successfully retrieved list",
                            content = @Content(schema = @Schema(implementation = Student.class))
                    )
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        ntfyNotification.sendnotification("GET:Retrieved all Student Records"+students);
        return ResponseEntity.ok(new ArrayList<>(students.values()));
}

@Operation(summary = GET_STUDENT_BY_ID, description = A_SPECIFIC_STUDENT_RECORD_BY_ID)
    @ApiResponses(
            value ={
                    @ApiResponse(
                            responseCode = STATUS_200,
                            description = "Student found",
                            content = @Content(schema = @Schema(implementation = Student.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Student not found",
                            content = @Content
                    )
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@Parameter(description = "ID of the student to retrieve",required =true)
                                                  @PathVariable Long id) {
    Student student = students.get(id);
    if (student == null) {
        ntfyNotification.sendnotification("GET ID:Student Not Found: Id"+id);
        return ResponseEntity.notFound().build();
    }
    ntfyNotification.sendnotification("GETID:Student Found: Id"+id);
    return ResponseEntity.ok(student);
}
@Operation(summary = UPDATE_A_STUDENT,description = UPDATES_AN_EXISTING_STUDENT_RECORD)
    @ApiResponses(
            value={
                    @ApiResponse(
                            responseCode =STATUS_200,
                            description = "Student updated successfully",
                            content =@Content(schema = @Schema(implementation = Student.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Student not found",
                            content = @Content
                    )
            }
    )

@PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @Parameter(description = "ID of the student to update",required =true)
            @PathVariable Long id,
            @RequestBody Student student){
        if(!students.containsKey(id)){
            ntfyNotification.sendnotification(("PUT ID:Updated Failed -Student Not Found: Id"+id));
            return ResponseEntity.notFound().build();
        }
        Student updatedStudent = new Student(id,student.name(),student.age());
        students.put(id,updatedStudent);

        ntfyNotification.sendnotification("PUT ID:Student Updated: Id"+id);
        return ResponseEntity.ok(updatedStudent);

}
@Operation(summary = DELETE_A_STUDENT,description = DELETES_A_STUDENT_RECORD_BY_ID)
    @ApiResponses(
            value = {
                    @ApiResponse(
                            responseCode = "204",
                            description = "Student deleted successfully",
                            content = @Content
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Student not found",
                            content =@Content
                    )
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Student> deleteStudent(
            @Parameter(description = "ID of Student to delete",required =true)
            @PathVariable Long id) {
    if (!students.containsKey(id)) {
        ntfyNotification.sendnotification("Delete Failed - Student Not Found: Id"+id);
        return ResponseEntity.notFound().build();
    }
    students.remove(id);
    ntfyNotification.sendnotification("Student Deleted successfully: Id"+id);
    return ResponseEntity.noContent().build();



}




}
