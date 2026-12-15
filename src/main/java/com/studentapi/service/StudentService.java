package com.studentapi.service;
import com.studentapi.model.*;
import com.studentapi.dto.*;
import com.studentapi.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
@Service @Transactional
public class StudentService {
 private final StudentRepository repo;
 private final CourseRepository related;
 public StudentService(StudentRepository repo, CourseRepository related) {this.repo=repo;this.related=related;}
 public Student get(Long id) {return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Student not found"));}
 public Page<Student> list(String q, Pageable p) {return repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(q,q,p);}
 public Student save(Long id,StudentRequest request) {
  Student item=id==null?new Student():get(id);
  if(repo.existsByEmailIgnoreCaseAndIdNot(request.email().trim(),id==null?0L:id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Duplicate email");
  item.setName(request.name().trim());
  item.setEmail(request.email().trim().toLowerCase(java.util.Locale.ROOT));
  return repo.saveAndFlush(item);
 }
 public void delete(Long id) { var item=get(id); item.getCourses().clear(); repo.delete(item); }
 public Student enroll(Long id,Long courseId,boolean add) {
  Student student=get(id); Course course=related.findById(courseId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found"));
  if(add) student.getCourses().add(course); else student.getCourses().remove(course);
  return repo.save(student);
 }
}
