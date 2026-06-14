package org.mql.student.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mql.student.models.Student;

public class StudentDaoImplTest {
    private StudentDao studentDao;

    @BeforeEach
    void setup(){
        studentDao = new StudentDaoImpl();

    }

    @Test
    public void testSelectAllStudents(){
        List<Student> students = studentDao.selectAllStudents();
        assertEquals(3, students.size());
    }

    @Test
    public void testSelectStudentById_WhenNotExists(){
        Student student = studentDao.selectStudentById(999);

        assertEquals(null, student);
    }
    
   
    // @Test
    // public void testSelectStudentById_WhenExists(){
    //     Student student = studentDao.selectStudentById(1);

    //     assertNull(student, "Un Id inexistant doit retourner null");
    // }
    
}