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
        studentReq.setDeleted(false);
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id)
    {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if(studentResp.isPresent())
        {
            return studentResp.get();
        }
        return null;
    }
    public List<Student> getAllStudent()
    {
       List<Student> studentlist =  studentRepository.findByDeletedIsFalse();
       return studentlist;
    }

    public Student updateStudent(Long id , Student studentreq)
    {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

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
        studentTosave.setDeleted(false);

        return studentRepository.save(studentTosave);
    }

    public boolean deleteStudent(Long id)
    {
        boolean isstudent = studentRepository.existsById(id);
        if(!isstudent) return false;

        studentRepository.deleteById(id);
        return true;
    }
    public boolean deleteStudentSoftly(Long id)
    {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty())
        {
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }
}
