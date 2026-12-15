package com.studentapi.controller;
import com.studentapi.model.*;
import com.studentapi.dto.*;
import com.studentapi.service.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/courses")
public class CourseController {
 private final CourseService service;
 public CourseController(CourseService service){this.service=service;}
 @GetMapping public Page<Course> list(@RequestParam(defaultValue="") String q, @org.springdoc.core.annotations.ParameterObject @org.springframework.data.web.PageableDefault(size=20,sort="id") Pageable pageable){return service.list(q,pageable);}
 @GetMapping("/{id}") public Course get(@PathVariable Long id){return service.get(id);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Course create(@Valid @RequestBody CourseRequest request){return service.save(null,request);}
 @PutMapping("/{id}") public Course update(@PathVariable Long id,@Valid @RequestBody CourseRequest request){return service.save(id,request);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
