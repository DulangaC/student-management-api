package com.studentapi.repository;
import com.studentapi.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;
public interface CourseRepository extends JpaRepository<Course,Long> {
 boolean existsByCodeIgnoreCaseAndIdNot(String value, Long id);
}
