package com.jspiders.BeanLifeCycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class DemoBean implements InitializingBean, DisposableBean {

    private String property;

    private int z1;

    public DemoBean(){
        System.out.println("1. Bean Creation : object of demo created.......");
    }
    public void setProperty(String property){
        this.property = property;

        System.out.println("2. Bean Initialization.....");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("3. custom Initialization......");
        this.z1=99;

    }
    public void executeTask(){
        System.out.println("4.utilizing the bean for logic execution...");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("5.Bean Destroyed");
    }

}
