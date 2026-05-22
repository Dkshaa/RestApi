package org.diksha.service;

import org.diksha.entity.Student;
import org.diksha.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.OptionalLong;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo studentRepo;


    @Override
    public Student saveStudent(Student st) {
        return studentRepo.save(st);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepo.findByDeletedFalse();
    }

    @Override
    public Student getActiveStudentById(int id) {
        return studentRepo.viewActiveStudent(id)
                .orElseThrow(()->new RuntimeException("Student not found!"));
    }

    @Override
    public Student updateStudent(int id, Student st) {
        Student existingStudent =  studentRepo.viewActiveStudent(id)
                .orElseThrow(()->new RuntimeException("Student not found!"));

        existingStudent.setName(st.getName());
        existingStudent.setAddress(st.getAddress());
        existingStudent.setDeleted(false);
        return studentRepo.save(existingStudent);

    }

    @Override
    public String softDeleteStudent(int id) {
        Student student =  studentRepo.viewActiveStudent(id)
                .orElseThrow(()->new RuntimeException("Student not found!"));

        student.setDeleted(true);
        studentRepo.save(student);

        return "Student deleted successfully";
    }
}
