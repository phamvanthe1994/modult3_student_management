package re.com.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id", columnDefinition = "int(10)")
    private int studentId;

    @Column(name = "student_name", columnDefinition = "varchar(100)", nullable = false)
    private String studentName;

    @Column(name = "student_age", columnDefinition = "int(10)", nullable = false)
    private int studentAge;

    @Column(name = "date_of_birth", columnDefinition = "date", nullable = false)
    private Date dateOfBirth;

    @Column(name = "email", columnDefinition = "varchar(255)", nullable = false)
    private String email;

    @Column(name = "avatar", columnDefinition = "varchar(255)")
    private String avatar;

    @Column(name = "status")
    private int status;
}
