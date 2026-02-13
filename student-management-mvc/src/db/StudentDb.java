package db;

import model.entites.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDb {
    private final List<Student> studentList;


    public StudentDb()
    {
        studentList = new ArrayList<>(){{
            add(new Student(
                    "Kimlong", Student.Gender.MALE, LocalDate.now().minusYears(19)
            ));
            add(new Student(
                    "Bidin Messi",Student.Gender.MALE,LocalDate.of(2005,5,25)
            ));
            add(new Student(
                    "Sok Pisey",Student.Gender.FEMALE,LocalDate.of(1990,2,28)
            ));
        }};
    }

    public List<Student> getStudentList() {
        return studentList;
    }
}
