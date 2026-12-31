package com.example.CRUD.service;

import com.example.CRUD.dto.CreateStudentRequestDto;
import com.example.CRUD.dto.CreateStudentResponseDto;
import com.example.CRUD.dto.UpdateStudentRequestDto;
import com.example.CRUD.dto.UpdateStudentResponseDto;
import com.example.CRUD.repository.StudentRepository;
import com.example.CRUD.entity.Student;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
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

        Student studentResp= studentRepository.save(student);

        return mapToDto(studentResp);

    }

    public CreateStudentResponseDto getStudent(Long id){

        Optional<Student> student = studentRepository.findByIdAndDeletedFalse(id);
        return student.map(this::mapToDto).orElse(null);
    }

    public List<CreateStudentResponseDto> getAllStudents(){
        List<Student> students = studentRepository.findByAndDeletedFalse();
        if(students.isEmpty()){
            return null;
        }
        return students.stream()
                .map(this::mapToDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id , UpdateStudentRequestDto updateStudentRequestDto){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student updatedStudent = existingStudent.get();

        updatedStudent.setName(updateStudentRequestDto.getName());
        updatedStudent.setAge(updateStudentRequestDto.getAge());
        updatedStudent.setRollno(updateStudentRequestDto.getRollNo());
        updatedStudent.setSubject(updateStudentRequestDto.getSubject());
        updatedStudent.setDeleted(false);
        updatedStudent.setUpdatedAt(LocalDateTime.now());
        studentRepository.save(updatedStudent);

        return mapToUpdateDto(updatedStudent);
    }

    public boolean deleteStudent(Long id){
        Optional<Student> student = studentRepository.findById(id);
        if(student.isEmpty()){
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }

    public Student softDelete(Long id){
        Optional<Student> student = studentRepository.findById(id);
        if(student.isEmpty()){
            return null;
        }
        student.get().setDeleted(true);
        return studentRepository.save(student.get());
    }


    public Student mapToEntity(CreateStudentRequestDto createStudentRequestDto){
        Student student = new Student();
        student.setName(createStudentRequestDto.getName());
        student.setAge(createStudentRequestDto.getAge());
        student.setEmail(createStudentRequestDto.getEmail());
        student.setRollno(createStudentRequestDto.getRollno());
        student.setSubject(createStudentRequestDto.getSubject());
        return student;
    }


    public CreateStudentResponseDto mapToDto(Student student){
        CreateStudentResponseDto createStudentResponseDto = new CreateStudentResponseDto();
        createStudentResponseDto.setId(student.getId());
        createStudentResponseDto.setName(student.getName());
        createStudentResponseDto.setAge(student.getAge());
        createStudentResponseDto.setEmail(student.getEmail());
        createStudentResponseDto.setRollno(student.getRollno());
        createStudentResponseDto.setSubject(student.getSubject());
        return createStudentResponseDto;
    }

    public UpdateStudentResponseDto mapToUpdateDto(Student student){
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
}
