package com.jspiders;

import com.jspiders.BeanLifeCycle.DemoBean;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "com.jspiders")
public class AppConfig {

    @Bean
    public Employee employee(){
        Employee e1 = new Employee();
        e1.setId(1);
        e1.setName("emp1");
        return e1;
    }

    @Bean
    @Scope("prototype")
    public DemoBean demoBean(){
        DemoBean bean = new DemoBean();
        bean.setProperty("this is value");

        return bean;
    }

}
