package com.studentapi.controller;
import com.studentapi.model.*;
import com.studentapi.dto.*;
import com.studentapi.service.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/students")
public class StudentController {
 private final StudentService service;
 public StudentController(StudentService service){this.service=service;}
 @GetMapping public Page<Student> list(@RequestParam(defaultValue="") String q, @org.springdoc.core.annotations.ParameterObject @org.springframework.data.web.PageableDefault(size=20,sort="id") Pageable pageable){return service.list(q,pageable);}
 @GetMapping("/{id}") public Student get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@Valid @RequestBody StudentRequest request){return service.save(null,request);}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@Valid @RequestBody StudentRequest request){return service.save(id,request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
 @PutMapping("/{id}/courses/{courseId}") public Student enroll(@PathVariable Long id,@PathVariable Long courseId){return service.enroll(id,courseId,true);}
 @DeleteMapping("/{id}/courses/{courseId}") public Student unenroll(@PathVariable Long id,@PathVariable Long courseId){return service.enroll(id,courseId,false);}
}
