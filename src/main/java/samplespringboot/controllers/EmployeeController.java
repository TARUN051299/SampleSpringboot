package samplespringboot.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import samplespringboot.NTFY_url.NTFYNotification;
import samplespringboot.databaseconnections.employeeservice.EmployeeService;
import samplespringboot.databaseconnections.entity.EmployeeEntity;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "EmployeeData",description = "All Employee data stored in database")
public class EmployeeController {

    private final EmployeeService employeeService;
    private  final NTFYNotification ntfyNotification;


    public EmployeeController(EmployeeService employeeService, NTFYNotification ntfyNotification) {
        this.employeeService = employeeService;
        System.out.println("sending msg to the ntfy");
        this.ntfyNotification = ntfyNotification;
    }

    @Operation(summary = "Creating all Employee details")
    @ApiResponses(
            value={
                    @ApiResponse(responseCode = "200",
                            description = "created successfully",
                            content = @Content(schema = @Schema (implementation = EmployeeEntity.class))
                    ),
                    @ApiResponse(responseCode = "404",
                    description = "Not found",
                    content =@Content )

            }



    )

    @PostMapping
    ResponseEntity<EmployeeEntity> create( @RequestBody EmployeeEntity employeeEntity){
        ntfyNotification.sendnotification(("POST:New employee data created:"+employeeEntity));
        return ResponseEntity.ok(employeeService.create(employeeEntity));
    }

    @Operation(summary = "Get all employee retrieved")
    @ApiResponses(
            value={
                    @ApiResponse(responseCode = "200",
                            description = " successfully retrieved",
                            content = @Content(schema = @Schema (implementation = EmployeeEntity.class))
                    ),
                    @ApiResponse(responseCode = "404",
                            description = "Not found",
                            content =@Content )

            }



    )

    @GetMapping
    ResponseEntity<List<EmployeeEntity>> getAll(){
        ntfyNotification.sendnotification("GET:All employee retrieved");
        return ResponseEntity.ok(employeeService.getAll());

    }

    @Operation(summary = "Get ID for employee details")
    @ApiResponses(
            value={
                    @ApiResponse(responseCode = "200",
                            description = "sucessfully Get id",
                            content = @Content(schema = @Schema (implementation = EmployeeEntity.class))
                    ),
                    @ApiResponse(responseCode = "404",
                            description = "Not found",
                            content =@Content )

            }



    )
    @GetMapping("/{id}")
    ResponseEntity<EmployeeEntity> getById(@Parameter(description = "ID of employee retrieved",required = true)
                                           @PathVariable Long id){
        ntfyNotification.sendnotification("GET ID:Student Not Found: Id"+id);


        return ResponseEntity.ok(employeeService.getById(id));
    }

    @Operation(summary = "Updated data for the employee id")
    @ApiResponses(
            value={
                    @ApiResponse(responseCode = "200",
                            description = "ID UPDATED Succesfully",
                            content = @Content(schema = @Schema (implementation = EmployeeEntity.class))
                    ),
                    @ApiResponse(responseCode = "404",
                            description = "Not found",
                            content =@Content )

            }



    )


    @PutMapping("/{id}")
    ResponseEntity<EmployeeEntity> update(@Parameter(description = "ID updated on employees",required = true)
                                          @PathVariable Long id){

        ntfyNotification.sendnotification(("PUT ID:Updated Failed -Student Not Found: Id"+id));
    return ResponseEntity.ok(employeeService.update(id));
    }

    @Operation(summary = "Deleting the data from employee id")
    @ApiResponses(
            value={
                    @ApiResponse(responseCode = "200",
                            description = "DELETE successfully",
                            content = @Content(schema = @Schema (implementation = EmployeeEntity.class))
                    ),
                    @ApiResponse(responseCode = "404",
                            description = "Not found",
                            content =@Content )

            }



    )

    @DeleteMapping("/{id}")
    ResponseEntity<EmployeeEntity> delete(@Parameter (description = "Delete employee id",required = true)
                                          @PathVariable Long id){


        employeeService.deleteById(id);
        ntfyNotification.sendnotification(("PUT ID:Updated Failed -Student Not Found: Id"+id));

        return ResponseEntity.ok().build();
    }

}
