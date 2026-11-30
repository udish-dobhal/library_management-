package com.in.Library_Management.Controller.Student;

import com.in.Library_Management.DTO.createStudentRequestDTO;
import com.in.Library_Management.DTO.createStudentResponseDTO;
import com.in.Library_Management.Entity.Student;
import com.in.Library_Management.Service.Student.StudentRegisterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student/register")
public class student_Register {

    private final StudentRegisterService registerService;

    public student_Register(StudentRegisterService registerService){
        this.registerService=registerService;
    }


    @PostMapping
    public ResponseEntity<createStudentResponseDTO> addStudent(
            @RequestBody createStudentRequestDTO reqDto
    ){
        createStudentResponseDTO addStudentDb= registerService.addStudent(reqDto);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(addStudentDb);

    }
}
