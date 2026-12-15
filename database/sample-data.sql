USE student_management;
INSERT INTO students (name,email) VALUES ('Amaya Perera','amaya@example.com'),('Nimal Silva','nimal@example.com');
INSERT INTO courses (code,title) VALUES ('CS101','Programming Fundamentals'),('DB101','Database Systems');
INSERT INTO enrollments (student_id,course_id) SELECT s.id,c.id FROM students s CROSS JOIN courses c WHERE s.email='amaya@example.com' AND c.code='CS101';
