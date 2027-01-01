package com.example.CRUD.service;

import com.example.CRUD.dto.CreateStudentRequestDto;
import com.example.CRUD.dto.CreateStudentResponseDto;
import com.example.CRUD.dto.UpdateStudentRequestDto;
import com.example.CRUD.dto.UpdateStudentResponseDto;
import com.example.CRUD.exception.DuplicateResourceException;
import com.example.CRUD.exception.ResourceNotFoundException;
import com.example.CRUD.repository.StudentRepository;
import com.example.CRUD.entity.Student;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto){
        Student student = mapToEntity(createStudentRequestDto);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);

        if(emailExists(student)){
            throw new DuplicateResourceException("student with email: "+ student.getEmail()+"already exists");
        }

        Student studentResp= studentRepository.save(student);

        return mapToDto(studentResp);

    }

    public CreateStudentResponseDto getStudent(Long id){

        Student student = studentRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student with id : "+ id +"not found"));

        return  mapToDto(student);
    }

    public List<CreateStudentResponseDto> getAllStudents(){
        List<Student> students = studentRepository.findByAndDeletedFalse();

        return students.stream()
                .map(this::mapToDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id , UpdateStudentRequestDto updateStudentRequestDto){
        Student existingStudent = studentRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student with id : "+ id +"not found"));

        existingStudent.setName(updateStudentRequestDto.getName());
        existingStudent.setAge(updateStudentRequestDto.getAge());
        existingStudent.setRollno(updateStudentRequestDto.getRollNo());
        existingStudent.setSubject(updateStudentRequestDto.getSubject());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());
        studentRepository.save(existingStudent);

        return mapToUpdateDto(existingStudent);
    }

    public void deleteStudent(Long id){
        Student studentToBeDeleted = studentRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student with id : "+ id +"not found"));

        studentRepository.deleteById(id);
    }

    public void softDelete(Long id){
        Student studentToBeDeleted = studentRepository
                .findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student with id : "+ id +"not found"));
        studentToBeDeleted.setDeleted(true);
        studentRepository.save(studentToBeDeleted);
    }


    private Student mapToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student = new Student();
        student.setName(createStudentRequestDto.getName());
        student.setAge(createStudentRequestDto.getAge());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setRollno(createStudentRequestDto.getRollno());
        student.setSubject(createStudentRequestDto.getSubject());
        return student;
    }


    private CreateStudentResponseDto mapToDto(Student student){
        CreateStudentResponseDto createStudentResponseDto = new CreateStudentResponseDto();
        createStudentResponseDto.setId(student.getId());
        createStudentResponseDto.setName(student.getName());
        createStudentResponseDto.setAge(student.getAge());
        createStudentResponseDto.setEmail(student.getEmail());
        createStudentResponseDto.setRollno(student.getRollno());
        createStudentResponseDto.setSubject(student.getSubject());
        return createStudentResponseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student){
        UpdateStudentResponseDto updateStudentResponseDto = new UpdateStudentResponseDto();
        updateStudentResponseDto.setId(student.getId());
        updateStudentResponseDto.setName(student.getName());
        updateStudentResponseDto.setAge(student.getAge());
        updateStudentResponseDto.setEmail(student.getEmail());
        updateStudentResponseDto.setRollNo(student.getRollno());
        updateStudentResponseDto.setSubject(student.getSubject());
        updateStudentResponseDto.setMessage("Update successful");
        updateStudentResponseDto.setUpdatedAt(student.getUpdatedAt());

        return  updateStudentResponseDto;
    }

    private boolean emailExists(Student student){
        return studentRepository.existsByEmail(student.getEmail());
    }
}
