package model.service;

import exception.StudentException;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entites.Student;

import java.util.List;

public interface StudentService {

    StudentResponseDto createStudent(StudentRequestDto requestDto);


    List<StudentResponseDto> getAllStudents();
    boolean deleteStudentById(Long id);
    StudentResponseDto updateStudentById(Long id , StudentRequestDto requestDto) throws StudentException;

    StudentResponseDto getStudentById(Long id) throws StudentException;



}
