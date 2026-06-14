package org.mql.student.business;

import java.util.List;

import org.mql.student.models.Student;

public interface StudentService {
    public List<Student> getAllStudents();
    public Student getStudentById(int id);
}
