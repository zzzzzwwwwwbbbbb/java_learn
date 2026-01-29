package org.example;

import java.util.Arrays;
import java.util.jar.JarEntry;

public class use_arrays {
    /*public static void copyofrange(){
        int a[] = new int[5];
        for (int i = 0 ;i <a.length;i++){
            a[i] = (int) (Math.random()*100);
        }
        System.out.println(Arrays.toString(a));
        int []b = Arrays.copyOfRange(a,0,4);
        System.out.println(Arrays.toString(b));
    }
    public static void arraysort(){
        int a[] = new int[5];
        for (int i = 0 ;i <a.length;i++){
            a[i] = (int) (Math.random()*100);
        }
        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
    }
    public static void binary_search(){
        int a[] = new int []{1000,20,88,444,599};
        System.out.println(Arrays.toString(a));
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.binarySearch(a,88));
    }
    public static void array_equal(){
        int a[] = new int []{1000,20,88,444,599};
        int b[] = new int []{1000,20,88,444,599};
        System.out.println(Arrays.equals(a,b));
    }
    public static void array_fill(){
        int a[] = new int [5];
        Arrays.fill(a,1);
        System.out.println(Arrays.toString(a));
    }*/
    public static void Arrays(){
        int a[][] = new  int[5][8];
        int b [] =  new  int[8];
        for (int i =0;i<8;i++){
            for (int j = 0;j<8;j++){
                a[i][j]=(int) (Math.random()*100);
            }
        }
        for (int []m : a){
            System.out.println(Arrays.toString(m));
        }
    }

    public static void main(String[] args) {
        //use_arrays.copyofrange();
        //use_arrays.arraysort();
        //use_arrays.binary_search();
        //use_arrays.array_equal();
        //use_arrays.array_fill();
        use_arrays.Arrays();
    }
}
