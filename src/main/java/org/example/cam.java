package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class cam {
    public static void main(String[] args) {
        for (int a = 1; a < 999; a++) {
            Scanner scanner = new Scanner(System.in);
            int i = scanner.nextInt();
            String day = i < 7 ? "今天是工作日" : "今天是星期天";
            System.out.println(day);
        }
    }
}
