package re.com.service;

import re.com.dto.request.StudentDTO;
import re.com.dto.request.StudentUpdateDTO;
import re.com.model.Student;

import java.util.List;

public interface StudentService {

    // Render
    List<Student> findAll(int pageNumber, int pageSize);

    long countAll();

    // find by id
    StudentUpdateDTO findById(int studentId);

    // add
    boolean save(StudentDTO studentDTO);

    // update
    boolean update(StudentUpdateDTO studentUpdateDTO);

    // delete
    boolean delete(int studentId);

    // find by name
    List<Student> findByName(String name);


}
