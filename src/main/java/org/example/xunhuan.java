package org.example;

import sun.print.SunMinMaxPage;

import java.time.DayOfWeek;
import java.util.Scanner;

public class xunhuan {

    public static void main(String[] args) {
       double F =0;
       double m = 0;
       float base = 1.2f;
       for ( int n=1;n>=0;n++){
           double result = Math.pow(base,n) ;
           F += 12000*result;
           System.out.println(n);
         if (F>=1000000)
               break;
       }
    }
}
