package org.example;

import java.util.Arrays;
import java.util.Random;

public class for_plus {

    public static void main(String[] args) {
        int []array =new  int[5];
        Random random = new Random();
        int max = 0;
        for (int i = 0 ; i<array.length;i++){
            array[i] = random.nextInt(1000);
        }
        System.out.println(Arrays.toString(array));
        for (int each : array){
            System.out.println(each);
            if (max<each){
                max = each ;
            }
        }
        System.out.println(max);
    }
}
