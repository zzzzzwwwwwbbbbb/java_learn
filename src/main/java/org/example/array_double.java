package org.example;

import java.util.Arrays;
import java.util.Random;

public class array_double {

    public static void main(String[] args) {
        int a[][] = new int[5][5];
        int max=a[0][0];
      int i ;
        int j ;
        int cow = 0;
        int row = 0;
        for ( i = 0 ; i<5;i++) {
            for ( j = 0; j < 5; j++) {
                a[i][j] = (int) (Math.random() * 100);
            }
        }
        for (int []m:a) {
            System.out.println(Arrays.toString(m));
        }
        for (i = 0 ;i<5;i++){
            for ( j = 0 ;j<5;j++){
                if (a[i][j]>max){
                    max = a[i][j];
                    cow = i;
                    row = j;
                }
            }
        }
        System.out.println(max);
        System.out.println(cow);
        System.out.println(row);
        }
    }
