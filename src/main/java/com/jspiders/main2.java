package com.jspiders;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main2 {
    public static void main(String[] args) {

        System.out.println("start");

        ApplicationContext context =
                new ClassPathXmlApplicationContext("ApplicationContext.xml");

        Service service = (Service) context.getBean("service");

//        service.crudOperationsOnRepo();


        System.out.println("program ends");
    }
}
