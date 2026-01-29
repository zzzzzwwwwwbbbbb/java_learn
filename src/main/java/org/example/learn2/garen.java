package org.example.learn2;

public class garen {
    public String name;
    protected float hp;
    static String copyright;
    public static void main(String[] args) {
        garen garen = new garen();
        org.example.learn2.garen.copyright="roit";
        garen.name = "name";
        System.out.println(garen.name);
        System.out.println(org.example.learn2.garen.copyright);
    }
}
