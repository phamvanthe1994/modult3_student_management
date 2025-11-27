package re.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.com.dto.request.StudentDTO;
import re.com.dto.request.StudentUpdateDTO;
import re.com.model.Student;
import re.com.repository.StudentRepository;
import re.com.service.StudentService;
import re.com.service.UploadFileService;

import java.util.List;

@Service
public class StudentServiceImp implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UploadFileService uploadFileService;

    @Override
    public List<Student> findAll(int pageNumber, int pageSize) {
        return studentRepository.findAll(pageNumber, pageSize);
    }

    @Override
    public long countAll() {
        return studentRepository.countAll();
    }

    @Override
    public StudentUpdateDTO findById(int studentId) {
        // Tìm thanh niên student
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new RuntimeException("Không tìm thấy thanh niên nào bạn ạ !");
        }
        // chuyển thanh niên Student tìm được về thanh niên updateDTO để làm việc với client
        StudentUpdateDTO studentUpdateDTO = new StudentUpdateDTO();

        studentUpdateDTO.setStudentId(studentId);
        studentUpdateDTO.setStudentName(student.getStudentName());
        studentUpdateDTO.setStudentAge(student.getStudentAge());
        studentUpdateDTO.setDateOfBirth(student.getDateOfBirth());
        studentUpdateDTO.setEmail(student.getEmail());
        studentUpdateDTO.setAvatar(student.getAvatar());
        studentUpdateDTO.setStatus(student.getStatus());
        return studentUpdateDTO;
    }


    @Override
    public boolean save(StudentDTO studentDTO) {
        // upload ảnh lên và lấy đường dẫn ảnh
        String imageURL = uploadFileService.uploadFile(studentDTO.getAvatarImageFile());

        // Chuyển studentDTO sang student
        Student student = new Student();
        student.setStudentId(studentDTO.getStudentId());
        student.setStudentName(studentDTO.getStudentName());
        student.setStudentAge(studentDTO.getStudentAge());
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setEmail(studentDTO.getEmail());
        student.setAvatar(imageURL);
        student.setStatus(studentDTO.getStatus());

        // gọi repository để thêm sinh viên mới
        return studentRepository.save(student);
    }


    @Override
    public boolean update(StudentUpdateDTO studentUpdateDTO) {
        // Tìm thanh niên student
        Student student = studentRepository.findById(studentUpdateDTO.getStudentId());
        if (student == null) {
            throw new RuntimeException("Không tìm thấy thanh niên nào bạn ơi!");
        }
        String imageURL = student.getAvatar(); // giữ ảnh cũ nếu không update

        // Nếu có ảnh mới thì upload thay thế
        if (studentUpdateDTO.getAvatarImageFile() != null) {
            imageURL = uploadFileService.uploadFile(studentUpdateDTO.getAvatarImageFile());
        }
        // update xong lại chuyển từ DTO về student để lưu

        student.setStudentName(studentUpdateDTO.getStudentName());
        student.setStudentAge(studentUpdateDTO.getStudentAge());
        student.setDateOfBirth(studentUpdateDTO.getDateOfBirth());
        student.setEmail(studentUpdateDTO.getEmail());
        student.setAvatar(imageURL);
        student.setStatus(studentUpdateDTO.getStatus());

        return studentRepository.update(student);
    }

    @Override
    public boolean delete(int studentId) {
        return studentRepository.delete(studentId);
    }

    @Override
    public List<Student> findByName(String name) {
        return studentRepository.findByName(name);
    }
}
