package org.example;

public class Hero {
    String name; //姓名

    float hp; //血量

    float armor; //护甲

    int moveSpeed; //移动速度

    void legendary(){}
    float getHp(){
        return hp;
    }
    void recover(float blood){
        hp = hp + blood;
    }
}
