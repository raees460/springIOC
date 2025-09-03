package com.jspiders;

public class Service {
    Repository repository;

    public void crudOperationsOnRepo(){
        System.out.println("iam crudOperationsOnRepo() executing repo methods...");
        repository.create();
        repository.findById();
        repository.updateById();
        repository.deleteById();
    }

}
