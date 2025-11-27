package re.com.repository;

import re.com.model.Student;

import java.util.List;

public interface StudentRepository {
    // Hiển thị có phân trang
    List<Student> findAll(int pageNumber, int pageSize);

    long countAll();

    // tìm theo id
    Student findById(int studentId);

    // Thêm mới
    boolean save(Student student);

    // update
    boolean update(Student student);

    // Xóa
    boolean delete(int studentId);

    // Tìm kiếm theo tên
    List<Student> findByName(String name);

}
