package com.bala.BeanDemo;

import org.springframework.stereotype.Component;

@Component
public class Ajith implements Actor{
    @Override
    public void act() {
        System.out.println("I am Ajith");
    }
}
