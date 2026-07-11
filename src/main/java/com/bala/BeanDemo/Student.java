package com.bala.BeanDemo;

import org.springframework.stereotype.Component;

@Component
public class Student {

    public void createDisplay(){
        System.out.println("Bean Init Method Calls");
    }

    public void destroyDisplay(){
        System.out.println("Bean Destroy Method Calls");
    }
}
