package com.jspiders;

public class Demo {

    int v1;

    double z1;

    public Demo(int v1){
        this.v1=v1;
    }

    public void test(){
        System.out.println("in test() of demo class......");
    }

    public void setZ1(double z1) {
        this.z1 = z1;
    }

    @Override
    public String toString() {
        return "Demo{" +
                "v1=" + v1 +
                ", z1=" + z1 +
                '}';
    }
}
