package com.example.CRUD.controller;

import com.example.CRUD.dto.CreateStudentRequestDto;
import com.example.CRUD.dto.CreateStudentResponseDto;
import com.example.CRUD.dto.UpdateStudentRequestDto;
import com.example.CRUD.dto.UpdateStudentResponseDto;
import com.example.CRUD.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> create(@RequestBody @Valid CreateStudentRequestDto createStudentRequestDto){
        CreateStudentResponseDto createStudentResponseDto= studentService.createStudent(createStudentRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createStudentResponseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudentById(@PathVariable Long id){
        CreateStudentResponseDto createStudentResponseDto = studentService.getStudent(id);
        return ResponseEntity.status(HttpStatus.OK).body(createStudentResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudents(){
        List<CreateStudentResponseDto> createStudentResponseDtos = studentService.getAllStudents();
        return ResponseEntity.status(HttpStatus.OK).body(createStudentResponseDtos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@PathVariable Long id,@Valid @RequestBody UpdateStudentRequestDto updateStudentRequestDto){
        UpdateStudentResponseDto updateStudentResponseDto = studentService.updateStudent(id , updateStudentRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(updateStudentResponseDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.OK).body("student is deleted ");
    }

    @PatchMapping("/{id}")
    public String deleteStudentSoft(@PathVariable Long id){
        studentService.softDelete(id);
        return "student is deleted ";
    }
}
