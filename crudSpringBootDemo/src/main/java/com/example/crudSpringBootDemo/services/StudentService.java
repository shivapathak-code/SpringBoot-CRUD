package com.example.crudSpringBootDemo.services;

import com.example.crudSpringBootDemo.entity.Student;
import com.example.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq)
    {
        System.out.println("Inside into service ");
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id)
    {
        Optional<Student> studentResp = studentRepository.findById(id);

        if(studentResp.isPresent())
        {
            return studentResp.get();
        }
        return null;
    }
    public List<Student> getAllStudent()
    {
       List<Student> studentlist =  studentRepository.findAll();
       return studentlist;
    }

    public Student updateStudent(Long id , Student studentreq)
    {
        Optional<Student> existingStudent = studentRepository.findById(id);

        if(existingStudent.isEmpty())
        {
            return null;
        }
        Student studentTosave = existingStudent.get();
        studentTosave.setName(studentreq.getName());
        studentTosave.setRollNo(studentreq.getRollNo());
        studentTosave.setAge(studentreq.getAge());
        studentTosave.setEmail(studentreq.getEmail());
        studentTosave.setSubject(studentreq.getSubject());

        return studentRepository.save(studentTosave);
    }

    public boolean deleteStudent(Long id)
    {
        boolean isstudent = studentRepository.existsById(id);
        if(!isstudent) return false;

        studentRepository.deleteById(id);
        return true;
    }
}
