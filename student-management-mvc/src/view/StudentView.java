package view;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class StudentView {

    private final static Scanner scanner =new Scanner(System.in);

    public StudentRequestDto displayStudentCreateDto() throws StudentException
    {
        System.out.print("[+] Enter Full Name :");
        String fullName = scanner.nextLine();
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new StudentException("Full name cannot be empty.");
        }
        System.out.print("[+] Enter Full Gender :");
        String gender = scanner.nextLine();
        if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
            throw new StudentException("Invalid gender. Please enter Male or Female.");
        }
        System.out.print("[+] Enter Full Date of Birth (Format YYYY-MM-DD) :");
        String dob = scanner.nextLine();


        try {
            String[] parts = dob.split("-");
            int year = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int day = Integer.parseInt(parts[2]);
            LocalDate dateOfBirth = LocalDate.of(year,month,day);
            return new StudentRequestDto(
                    fullName,gender,dateOfBirth
            );
        }catch (Exception e) {
            throw new StudentException("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    public void displaySingleStudent(StudentResponseDto responseDto) {
        Table table = new Table(
                4, BorderStyle.CLASSIC
        );
        table.addCell("Student Information",new CellStyle(CellStyle.HorizontalAlign.center),4);
        table.addCell("ID");
        table.addCell(responseDto.id().toString(),3);
        table.addCell("fullName");
        table.addCell(responseDto.fullName(),3);
        table.addCell("Gender");
        table.addCell(responseDto.gender(),3);
        table.addCell("Date of Birth");
        table.addCell(responseDto.dateOfBirth().toString(),3);

        System.out.println(table.render());
    }

    public void displayStudentList(List<StudentResponseDto> students){
        Table table = new Table(4,BorderStyle.CLASSIC);
        String[] colunms = {"ID","FULLNAME","GENDER","DATEOFBIRTH"};
        for (String columns : colunms)
        {
            table.addCell(columns);
        }
        students.forEach(student ->{
            table.addCell(student.id().toString());
            table.addCell(student.fullName());
            table.addCell(student.gender());
            table.addCell(student.dateOfBirth().toString());

        });
        System.out.println(table.render());
    }
    public Long showIdInput() {
        System.out.print("[!] Enter ID :");
        return Long.parseLong(scanner.nextLine());
    }

    public int showMenuAndGetOption()
    {
        System.out.println("""
                1. Create
                2. Show All Students
                3. Delete Student by ID
                4. Update Student by ID
                0.Exist
                """);
        System.out.print("Choose an option :");
        return Integer.parseInt(scanner.nextLine());
    }


}
