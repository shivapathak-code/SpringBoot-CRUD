package com.example.crudSpringBootDemo.services;

import com.example.crudSpringBootDemo.dto.StudentReqDTO;
import com.example.crudSpringBootDemo.dto.StudentResDTO;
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

    public StudentResDTO createStudent(StudentReqDTO studentReqDTO)
    {
        Student student = mapToEntity(studentReqDTO);
        Student studentRes = studentRepository.save(student);
        return mapToDto(studentRes);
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
    private Student mapToEntity(StudentReqDTO studentReqDTO)
    {
        Student student = new Student();
        student.setName(StudentReqDTO.getName());
        student.setEmail(StudentReqDTO.getEmail());
        student.setAge(StudentReqDTO.getAge());
        student.setRollNo(StudentReqDTO.getRoll());
        student.setSubject(StudentReqDTO.getSubject);
        student.getDeleted(false);
        return student;


    }
    private StudentResDTO mapToDto(Student student)
    {
        StudentResDTO studentResDTO = new StudentResDTO();
        studentResDTO.setId(student.getId());
        studentResDTO.setAge(student.getAge());
        studentResDTO.setEmail(student.getEmail());
        studentResDTO.setName(student.getName());
        studentResDTO.setRollNo(student.getRollNo());
        studentResDTO.setSubject(student.getSubject());
        studentResDTO.setMessage("student saved successfully");
        return studentResDTO;
    }
}
