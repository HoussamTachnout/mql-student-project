package org.mql.student.dao;
import java.util.List;
import java.util.Vector;


import org.mql.student.models.Student;

public class StudentDaoFake implements StudentDao {
    private List<Student> students;

    public StudentDaoFake() {
        students = new Vector<Student>();
        students.add(new Student(1, "John", "Doe", "john.doe@example.com", "1990-01-01"));
        students.add(new Student(2, "Jane", "Smith", "jane.smith@example.com", "1992-01-01"));
        students.add(new Student(3, "Bob", "Johnson", "bob.johnson@example.com", "1988-01-01"));
    }

    @Override
    public List<Student> selectAllStudents() {
        return students;
    }

    @Override
    public Student selectStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
    }
