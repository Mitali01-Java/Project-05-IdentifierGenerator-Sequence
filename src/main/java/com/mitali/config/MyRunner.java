package com.mitali.config;

import com.mitali.entity.StudentSequence;
import com.mitali.service.StudentSequenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    private StudentSequenceService studentSequenceService;

    private static void printStudent(StudentSequence studentSequence) {
        System.out.println("Studentid : " + studentSequence.getSid());
        System.out.println("Name : " +studentSequence.getSname());
        System.out.println("Age : " + studentSequence.getAge());

        System.out.println("--".repeat(25));
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {

        StudentSequence studentSequence = new StudentSequence();
        studentSequence.setSname("CC");
        studentSequence.setAge(26);
        studentSequenceService.SaveStudent(studentSequence);
        printStudent(studentSequence);
        //

    }
}
