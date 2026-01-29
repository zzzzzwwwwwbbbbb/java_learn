package org.example.learn2;

import sun.security.jca.GetInstance;

public class Hero {
    private  Hero(){}

    private static Hero Instance = new Hero();

    public static Hero getInstance(){
        return Instance;
    }
}
