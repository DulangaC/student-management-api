package com.studentapi;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:students;DB_CLOSE_DELAY=-1","spring.datasource.username=sa","spring.datasource.password=","spring.jpa.hibernate.ddl-auto=create-drop"})
@AutoConfigureMockMvc
class StudentApiTest {
 @Autowired MockMvc mvc;
 @Test void createAndRejectDuplicate() throws Exception {
  String body="{\"name\":\"Test Student\",\"email\":\"test@example.com\"}";
  mvc.perform(post("/api/students").contentType("application/json").content(body)).andExpect(status().isCreated()).andExpect(jsonPath("$.email").value("test@example.com"));
  mvc.perform(post("/api/students").contentType("application/json").content(body)).andExpect(status().isConflict());
 }
 @Test void rejectsInvalidInput() throws Exception {mvc.perform(post("/api/students").contentType("application/json").content("{}")).andExpect(status().isBadRequest());}
 @Test void missingStudent() throws Exception {mvc.perform(get("/api/students/999999")).andExpect(status().isNotFound());}
}
