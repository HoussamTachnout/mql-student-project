package org.mql.student.dao;

import java.util.List;
import java.util.Vector;

import org.mql.parser.XMLNode;
import org.mql.student.models.Student;

public class StudentDaoImpl implements StudentDao {
    private List<Student> students;

    private XMLNode root;

    public StudentDaoImpl() {
        try {
            String path = ClassLoader.getSystemResource("db.xml").getPath();
            this.root = new XMLNode(path);
        } catch (Exception e) {
            throw new RuntimeException("Erreur critique lors du parsing XML", e);        }
    }

    @Override
    public List<Student> selectAllStudents() {
        students = new Vector<Student>();
        if (root == null)
            return students;
        XMLNode[] studentsNodes = root.children();
        for (XMLNode node : studentsNodes) {
            Student s = new Student();
            
            String idValue = node.child("id").getValue();
            
            s.setId(Integer.parseInt(idValue));
            s.setFirstName(node.child("firstName").getValue());
            s.setLastName(node.child("lastName").getValue());
            s.setEmail(node.child("email").getValue());
            s.setBirthDate(node.child("birthDate").getValue());
            students.add(s);
        }
        return students;
    }

    @Override
    public Student selectStudentById(int id) {
        if (root == null)
            return null;

        XMLNode[] studentNodes = root.children();

        for (XMLNode node : studentNodes) {
            if ("student".equals(node.getName())) {
                String idStr = node.child("id").getValue();

                if (idStr != null && Integer.parseInt(idStr) == id) {
                    return new Student(
                        Integer.parseInt(idStr),
                        node.child("firstName").getValue(),
                        node.child("lastName").getValue(),
                        node.child("email").getValue(),
                        node.child("birthDate").getValue()
                    );
                }
            }
        }
        return null;

    }

}
