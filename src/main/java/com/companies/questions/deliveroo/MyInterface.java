package com.companies.questions.deliveroo;

public interface MyInterface {

    default int a(){

        return 0;
    }
    default int a(int a){
        return -1;
    }
}
