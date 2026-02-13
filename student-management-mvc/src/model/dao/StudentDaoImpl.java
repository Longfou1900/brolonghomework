package model.dao;

import db.StudentDb;
import model.entites.Student;

import java.util.List;

public class StudentDaoImpl  implements StudentDao{

    private final StudentDb studentDb;
    public StudentDaoImpl(StudentDb studentDb)
    {
        this.studentDb=studentDb;
    }

    @Override
    public Student save(Student student) {
        studentDb.getStudentList().add(student);
        return student;
    }

    @Override
    public List<Student> getAll() {
        return studentDb.getStudentList();
    }

    @Override
    public boolean deleteByID(Long id) {
        return studentDb.getStudentList().removeIf(
                student ->student.getId().equals(id)
        );
    }

    @Override
    public Student updateById(Long id, Student student) {
        for (int i = 0;i<studentDb.getStudentList().size();i++)
        {
            if (studentDb.getStudentList().get(i).getId().equals(id)){
                studentDb.getStudentList().get(i).setId(id);
                studentDb.getStudentList().get(i).setFullName(student.getFullName());
                studentDb.getStudentList().get(i).setDateOfBirth(student.getDateOfBirth());
                return studentDb.getStudentList().get(i);
            }
        }
        return null;
    }

    @Override
    public Student findById(Long id) {
        return studentDb.getStudentList().stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElse(null);
    }


}
