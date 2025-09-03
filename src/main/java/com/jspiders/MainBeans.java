package com.jspiders;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainBeans {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee e1 = context.getBean(Employee.class);
        System.out.println(e1.toString());
    }
}
