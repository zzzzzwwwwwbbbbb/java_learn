package org.example;

public class Arrays {
    public static void main(String[] args) {
        int a[][] = new int[5][8];
        int i;
        int j;
        for ( i =0;i<5;i++) {
            for (j = 0; j < 8; j++) {
                a[i][j] = (int) (Math.random() * 100);
            }
        }
        System.out.println(java.util.Arrays.deepToString(a));
        int []b = new int[5*8];
        for ( i = 0 ; i<5;i++){
            System.arraycopy(a[i],0,b,i*8,8);
        }
        System.out.println(java.util.Arrays.toString(b));
        java.util.Arrays.sort(b);
        for (i = 0 ; i<5;i++){
            System.arraycopy(b,i*8,a[i],0,8);
        }

    }


}
