package com.bala.BeanDemo;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.beans.factory.config.ConfigurableListableBeanFactory;

public class CustomBeanFactoryPostProcessor implements BeanFactoryPostProcessor {
    @Override
    public void postProcessBeanFactory(ConfigurableListableBeanFactory beanFactory) throws BeansException {
        String[]  beanDefinitionNames= beanFactory.getBeanDefinitionNames();
        for (String beanDefnName : beanDefinitionNames){
            System.out.println();
            System.out.println(beanDefnName + " -> " + beanFactory.getBeanDefinition(beanDefnName));
            System.out.println();
            if(beanDefnName.equalsIgnoreCase("teacher")){
                BeanDefinition beanDefinition = beanFactory.getBeanDefinition(beanDefnName);
                beanDefinition.setScope(BeanDefinition.SCOPE_PROTOTYPE);
                beanDefinition.setInitMethodName("init");
                System.out.println(beanDefnName + " -> " + beanFactory.getBeanDefinition(beanDefnName));
            }
        }
    }
}
