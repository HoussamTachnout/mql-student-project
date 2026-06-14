package org.mql.student.business;

import java.util.List;

import org.mql.student.dao.StudentDao;
import org.mql.student.models.Student;

public class StudentServiceDefault implements StudentService {
    private StudentDao studentDao;

    public StudentServiceDefault(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDao.selectAllStudents();
    }

    @Override
    public Student getStudentById(int id) {
        return studentDao.selectStudentById(id);
    }
    
}
