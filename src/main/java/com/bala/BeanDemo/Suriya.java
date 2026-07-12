package com.bala.BeanDemo;

import org.springframework.stereotype.Component;

@Component
public class Suriya implements Actor{
    @Override
    public void act() {
        System.out.println("I am Suriya");
    }
}
