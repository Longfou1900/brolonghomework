package model.service;

import exception.StudentException;
import mapper.StudentMapper;
import model.dao.StudentDao;
import model.dto.StudentRequestDto;
import model.dto.StudentResponseDto;
import model.entites.Student;

import java.util.List;
import java.util.Objects;

public class StudentServiceImpl implements StudentService {

    private final StudentDao dao;
    private final StudentMapper mapper;

    public StudentServiceImpl(StudentDao dao,StudentMapper mapper)
    {
        this.dao = dao;
        this.mapper= mapper;
    }


    @Override
    public StudentResponseDto createStudent(StudentRequestDto requestDto) {
        Student student = mapper.fromStudentRequestDto(requestDto);
        Student saveStudent = dao.save(student);

        return mapper.toStudentResponse(saveStudent);
    }

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return dao.getAll().stream()
                .map(mapper::toStudentResponse)
                .toList();

    }

    @Override
    public boolean deleteStudentById(Long id) {
        if (Objects.isNull(id)) {
            return false;
        }
        return dao.deleteByID(id);
    }

    @Override
    public StudentResponseDto updateStudentById(Long id, StudentRequestDto requestDto) throws StudentException {
        if (Objects.isNull(id) || requestDto == null) {
            throw new StudentException("Invalid ID or student data.");
        }

        Student existing = dao.findById(id);
        if (existing == null) {
            throw new StudentException("Student with ID " + id + " does not exist.");
        }

        Student updated = mapper.fromStudentRequestDto(requestDto);
        updated.setId(id);

        Student result = dao.updateById(id, updated);
        if (result == null) {
            throw new StudentException("Failed to update student with ID " + id);
        }

        return mapper.toStudentResponse(result);
    }

    @Override
    public StudentResponseDto getStudentById(Long id) throws StudentException {
        if (Objects.isNull(id)) {
            throw new StudentException("ID cannot be null.");
        }

        Student student = dao.findById(id);
        if (student == null) {
            throw new StudentException("Student with ID " + id + " not found.");
        }

        return mapper.toStudentResponse(student);
    }


}
