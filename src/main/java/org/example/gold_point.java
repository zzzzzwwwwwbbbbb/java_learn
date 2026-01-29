package org.example;


import javax.swing.text.GapContent;
import java.util.concurrent.ForkJoinPool;

public class gold_point {
    public static void main(String[] args) {

        int BestA =1;
        int Bestb =1;
        double clostest = 100;
        double gold = 0.618;
        for (int a = 1; a <= 20; a++) {
            for (int b = 1; b <= 20; b++) {
                if (a % 2 == 0 && b % 2 == 0){
                    continue;
                }
                double n = (double) a / b;
                double gap;
                if (n < gold) {
                    gap = gold - n;
                } else {
                    gap = n - gold;
                }
                if (gap < clostest) {
                    clostest = gap;
                    BestA =a;
                    Bestb = b;

                }
            }
        }
        System.out.println("最佳分数: " + BestA + "/" + Bestb);
        System.out.println("计算值: " + ((double) BestA / Bestb));
        System.out.println("与黄金分割点的差距: " + clostest);
    }
}
