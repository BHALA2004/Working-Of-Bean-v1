package com.bala.BeanDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.BufferedInputStream;
import java.io.BufferedReader;

@SpringBootApplication
public class BeanDemoApplication {

	public static void main(String[] args) {

        //Explicitly Close BY Developer the Destroy Method Automatically Calls
        //ConfigurableApplicationContext configurableApplicationContext = SpringApplication.run(BeanDemoApplication.class, args);
        //configurableApplicationContext.close();

        //Try With Resources Automatically Calls the close method because its wrapped with Autocloseable Interface
//        try(ConfigurableApplicationContext context = SpringApplication.run(BeanDemoApplication.class, args)){
//
//        }

        //This is to inform that JVM while you shut down -> Destroy Container or App Context -> while App Context Destroy -> Bean Destroy Methods calls
        ConfigurableApplicationContext configurableApplicationContext = SpringApplication.run(BeanDemoApplication.class, args);
        configurableApplicationContext.registerShutdownHook();



	}

}
