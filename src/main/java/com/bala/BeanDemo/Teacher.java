package com.bala.BeanDemo;


import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class Teacher implements InitializingBean, DisposableBean {

    public Teacher() {
        System.out.println("Teacher Bean Constructor is Executing while create a bean via @Component Annotation");
    }

    @PostConstruct
    public void create(){
        System.out.println("Execute PostConstruct");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("After PostConstruct After Properties Set Called");
    }

    public void init(){
        System.out.println("Teacher Init Method Calls");
    }

    @PreDestroy
    public void destroying(){
        System.out.println("Destroy is Executing");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Using Disposable , the Destroy method is called");
    }

}
