package com.jspiders.BeanLifeCycle;

import com.jspiders.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        System.out.println("program starts");

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        DemoBean demoBean = context.getBean(DemoBean.class);

        demoBean.executeTask();//for execution

        context.close();//for destroying bean

        System.out.println("program ends");
    }
}
