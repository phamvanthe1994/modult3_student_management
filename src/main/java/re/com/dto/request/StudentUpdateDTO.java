package re.com.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.*;
import java.util.Date;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class StudentUpdateDTO {
    private int studentId;

    @NotBlank(message = "Tên sinh viên không được để trống !")
    private String studentName;

    @NotNull(message = "Tuổi sinh viên không được để trống")
    @Min(value = 18, message = "Tuổi sinh viên không được nhỏ hơn 18")
    @Max(value = 120, message = "Tuổi sinh viên không được lớn hơn 120")
    private Integer studentAge;

    @NotNull(message = "ngày tháng năm sinh không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date dateOfBirth;

    @NotBlank(message = "email không được để trống")
    @Email
    private String email;

    private MultipartFile avatarImageFile;

    private String avatar;

    @Min(value = 0)
    @Max(value = 2)
    private int status = 1;
}
