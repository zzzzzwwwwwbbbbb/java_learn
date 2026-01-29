package org.example;

public class shuixianhua {
    public static void main(String[] args) {
        for (int num =100 ; num <=999;num++){
            int b = num/100;
            int s = (num%100)/10;
            int g = num%10;

            int bsg = b*b*b+s*s*s+g*g*g;

            if (bsg == num){
                System.out.println(num);
            }
        }
    }
}
