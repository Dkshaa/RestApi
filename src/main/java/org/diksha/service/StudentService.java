package org.diksha.service;

import org.diksha.entity.Student;
import org.diksha.repository.StudentRepo;

import java.util.List;

public interface StudentService {
    Student saveStudent(Student st);

    List<Student> getAllStudents();

    Student getActiveStudentById(int id);

    Student updateStudent (int id, Student st);

    String softDeleteStudent(int id);
}
