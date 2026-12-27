package com.example.CRUD.Service;

import com.example.CRUD.Repository.StudentRepository;
import com.example.CRUD.entity.Student;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Component
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentRes){
        return studentRepository.save(studentRes);
    }

    public Student getStudent(Long id){
        Optional<Student> student = studentRepository.findByIdAndDeletedFalse(id);
        return student.orElse(null);
    }

    public List<Student> getAllStudents(){
        List<Student> students = studentRepository.findByAndDeletedFalse();
        if(students.isEmpty()){
            return null;
        }
        return students;
    }

    public Student updateStudent(Long id ,Student studentRes){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student updatedStudent = existingStudent.get();

        updatedStudent.setName(studentRes.getName());
        updatedStudent.setAge(studentRes.getAge());
        updatedStudent.setEmail(studentRes.getEmail());
        updatedStudent.setRollno(studentRes.getRollno());
        updatedStudent.setSubject(studentRes.getSubject());

        studentRepository.save(updatedStudent);

        return updatedStudent;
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
}
