package controller;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.service.StudentService;
import view.StudentView;

public class StudentController {
    private final StudentView view;
    private final StudentService service;



    public StudentController(StudentView view, StudentService service)
        {

            this.view=view;
            this.service=service;
        }
    public void create() {
        try {
            StudentRequestDto request = view.displayStudentCreateDto();
            StudentResponseDto response = service.createStudent(request);
            view.displaySingleStudent(response);
        } catch (StudentException e) {
            System.out.println("[!] Error: " + e.getMessage());
        }
    }
    public void showAllStudents()
    {
        view.displayStudentList(
                service.getAllStudents()
        );
    }
    public void remove() {
        showAllStudents();
        Long id = view.showIdInput();
        if (service.deleteStudentById(id))
        {
            System.out.println("Removed Successfully");
        }
        else {
            System.out.println("Fail to remove");
        }
    }
    public void update() {
        showAllStudents();
        Long id = view.showIdInput();

        try {
            StudentRequestDto studentToUpdate = view.displayStudentCreateDto();
            StudentResponseDto studentAfterUpdate = service.updateStudentById(id, studentToUpdate);
            view.displaySingleStudent(studentAfterUpdate);
        }catch (StudentException e) {
            System.out.println("[!] Update failed wrong id : " + e.getMessage());
        }

    }


    public void run() throws StudentException {
        while (true) {
            int option = view.showMenuAndGetOption();

            switch (option)
            {
                case 1 -> create();
                case 2 -> showAllStudents();
                case 3 -> remove();
                case 4 -> update();
                case 0 -> {
                    System.out.println("Exiting....");
                    System.exit(0);
                }
            }
        }
    }
}
