package org.mql.student.business;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mql.student.dao.StudentDao;
import org.mql.student.dao.StudentDaoFake;
import org.mql.student.models.Student;

public class StudentServiceTest {
    private StudentService studentService;

    @BeforeEach
    void setup(){
        StudentDao studentDao = new StudentDaoFake();
        studentService = new StudentServiceDefault(studentDao);
    }

    @Test
    public void testGetAllStudents(){
        List<Student> students = studentService.getAllStudents();
        assertEquals(3, students.size());
    }

    @Test
    public void testGetStudentById(){
        Student student = studentService.getStudentById(1);
        assertEquals("John", student.getFirstName());
        assertEquals("Doe", student.getLastName());
    }


}
