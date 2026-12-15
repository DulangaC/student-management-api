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
public class CourseService {
 private final CourseRepository repo;
 private final StudentRepository related;
 public CourseService(CourseRepository repo, StudentRepository related) {this.repo=repo;this.related=related;}
 public Course get(Long id) {return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Course not found"));}
 public Page<Course> list(String q, Pageable p) {return repo.findAll(p);}
 public Course save(Long id,CourseRequest request) {
  Course item=id==null?new Course():get(id);
  if(repo.existsByCodeIgnoreCaseAndIdNot(request.code().trim(),id==null?0L:id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Duplicate code");
  item.setCode(request.code().trim().toUpperCase(java.util.Locale.ROOT));
  item.setTitle(request.title().trim());
  return repo.saveAndFlush(item);
 }
 public void delete(Long id) { var item=get(id); if(related.existsByCourses_Id(id)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Course has enrolled students"); repo.delete(item); }
}
