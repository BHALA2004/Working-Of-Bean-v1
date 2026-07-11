package com.bala.BeanDemo;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class TeacherClient {
    private final Teacher teacher;

    public TeacherClient(Teacher teacher) {
        System.out.println("Teacher Client Bean is Created , DI Completed");
        this.teacher = teacher;
    }

    @PostConstruct
    public void display(){
        System.out.println("Teacher Client Post construct Calls");
    }
}
