package model.dao;

import model.entites.Student;

import java.util.List;

public interface StudentDao {
    Student save(Student student);

    List<Student> getAll();

    boolean deleteByID(Long id);

    Student updateById(Long id, Student student);

    Student findById(Long id);

}
