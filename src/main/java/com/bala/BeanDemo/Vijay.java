package com.bala.BeanDemo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component(value = "vijaying")
public class Vijay implements Actor{
    @Override
    public void act() {
        System.out.println("I am Vijay");
    }
}
