package com.example;

import com.example.tuition.Teacher;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TeacherSubjectSpringbootApplication {

    public static void main(String[] args) {

        ApplicationContext context =SpringApplication.run(TeacherSubjectSpringbootApplication.class, args);
        Teacher t =(Teacher)context.getBean(Teacher.class);
        t.StartClass();


    }

}
