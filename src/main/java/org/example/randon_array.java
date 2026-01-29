package org.example;

import java.util.Arrays;
import java.util.Random;

public class randon_array {
    public static void main(String[] args) {
        Random random = new Random();
        int a[] = new int[random.nextInt(10)];
        int b[] = new int[random.nextInt(10)];
        int c[] = new int[a.length + b.length];
        for (int i = 0; i < a.length; i++) {
            a[i] = random.nextInt(100);
        }
        System.out.println(Arrays.toString(a));
        for (int j = 0; j < b.length; j++) {
            b[j] = random.nextInt(100);
        }
        System.out.println(Arrays.toString(b));
        System.arraycopy(a, 0, c, 0, a.length);
        System.arraycopy(b,0,c,a.length,b.length);
        System.out.println(Arrays.toString(c));
        }
    }
