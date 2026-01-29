package org.example.learn3;

public class h1 {
    public static void main(String[] args) {
        Hero_type heroType = Hero_type.TANK;
        switch (heroType){
            case TANK:
                System.out.println("坦克");
            case PUSH:
                System.out.println("推进");
        }
        for (Hero_type h: Hero_type.values()) {
            System.out.println(h);
        }
    }
}
