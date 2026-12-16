package com.example.crudSpringBootDemo.controller;

import com.example.crudSpringBootDemo.dto.StudentReqDTO;
import com.example.crudSpringBootDemo.dto.StudentResDTO;
import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController  {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<StudentResDTO> createStudent(@Valid @RequestBody StudentReqDTO studentReqDTO)
    {
        System.out.println("Inside into controller ");
        StudentResDTO createdStudent = studentService.createStudent(studentReqDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }
    @GetMapping("/get")
    public ResponseEntity<Student>getStudent(@RequestParam Long id)
    {
        Student studentResp = studentService.getStudent(id);

        if(studentResp == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>>getAllStudent()
    {
        List<Student> studentList = studentService.getAllStudent();

        if(studentList.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @PutMapping("/update")
    public ResponseEntity<Student>updateStudent(@RequestParam Long id ,@RequestBody Student studentreq)
    {
        Student studentResp = studentService.updateStudent(id , studentreq);

        if(studentResp == null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<String>deleteStudent(@RequestParam Long id)
    {
        Boolean isdeleted = studentService.deleteStudent(id);
        if(!isdeleted)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Records deleted");
    }

    @PatchMapping("/soft-delete")
    public ResponseEntity<String>deleteStudentSoftly(@RequestParam Long id)
    {
        Boolean isdeleted = studentService.deleteStudentSoftly(id);
        if(!isdeleted)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Records deleted");
    }


}
