package re.com.repository.imp;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import re.com.model.Student;
import re.com.repository.StudentRepository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Repository
public class StudentRepositoryImp implements StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Student> findAll(int pageNumber, int pageSize) {
        return entityManager.createQuery("from Student ", Student.class)
                .setFirstResult((pageNumber - 1) * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
    }

    @Override
    public long countAll() {
        return entityManager.createQuery("select count(s) from Student s ", Long.class)
                .getSingleResult();
    }

    @Override
    public Student findById(int studentId) {
        return entityManager.find(Student.class, studentId);
        // tí nếu sai thì check ở đây
    }

    @Transactional
    @Override
    public boolean save(Student student) {
        try {
            entityManager.persist(student);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean update(Student student) {
        try {
            entityManager.merge(student);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Transactional
    @Override
    public boolean delete(int studentId) {
        try {
            Student student = entityManager.find(Student.class, studentId);
            entityManager.remove(student);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Student> findByName(String name) {
        return entityManager.createQuery("from Student s where lower(s.studentName) like lower(:studentName) ", Student.class)
                .setParameter("studentName", "%" + name + "%")
                .getResultList();
    }
}
