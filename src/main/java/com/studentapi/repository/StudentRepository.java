package com.studentapi.repository;
import com.studentapi.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;
public interface StudentRepository extends JpaRepository<Student,Long> {
 boolean existsByEmailIgnoreCaseAndIdNot(String value, Long id);
 Page<Student> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name,String email,Pageable pageable);
 boolean existsByCourses_Id(Long id);
}
