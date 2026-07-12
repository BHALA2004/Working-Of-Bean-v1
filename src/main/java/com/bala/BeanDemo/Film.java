package com.bala.BeanDemo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Film {

    private Actor vijaying;

    public Film(@Qualifier(value = "vijaying") Actor vijaying) {
        this.vijaying = vijaying;
    }

    public void display(){
        vijaying.act();
    }
}
