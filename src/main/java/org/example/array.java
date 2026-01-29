package org.example;

import java.util.Arrays;

public class array {

    public static void main(String[] args) {
        int[] a = new int[5];
        for (int i = 0; i < a.length; i++) {
            a[i] = (int) (Math.random() * 100);
        }
        System.out.println(Arrays.toString(a));
        /*for (int i=1;i < a.length; i++){
            if (a[0]>a[i]){
                int temp  = a[0];
                a[0] = a[i];
                a[i] = temp;
            }
        }*/
/*选择排序
        for (int j = 0; j < a.length; j++) {
            for (int i = j + 1; i < a.length; i++) {
                if (a[j] > a[i]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }

        }
        System.out.println(Arrays.toString(a));*/
        for (int j = 0 ; j<a.length;j++){                //bubblesort
            for (int i = 0 ; i <a.length-1;i++){
                if (a[i]>a[i+1]){
                    int temp = a[i];
                    a[i] = a[i+1];
                    a[i+1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(a));
    }
}