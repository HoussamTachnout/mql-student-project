package org.mql.student.dao;

import java.util.List;

import org.mql.student.models.Student;

public interface StudentDao {
    public List<Student> selectAllStudents();
    public Student selectStudentById(int id);
    
}
