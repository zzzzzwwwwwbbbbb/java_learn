package Node;

import com.sun.org.apache.xalan.internal.xsltc.runtime.Node;

import java.util.Arrays;

public class compare {
    public static void main(String[] args) {
        int num []  = new int[40000];
        long current_time = 0 ;
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) (Math.random() * 10000);
        }
        current_time = System.currentTimeMillis();
        Arrays.sort(num);
        System.out.println(System.currentTimeMillis()-current_time);
        current_time = System.currentTimeMillis();
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) (Math.random() * 10000);
        }
        for (int i = 0 ; i<num.length;i++){
            for (int j = 0 ;j<num.length-1-i;j++){
                if (num[j]> num[j+1]){
                    int temp = num[j];
                    num[j] = num[j+1];
                    num[j+1] = temp;
                }
            }
        }
        System.out.println("冒泡排序用时"+(System.currentTimeMillis()-current_time));
        current_time = System.currentTimeMillis();
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) (Math.random() * 10000);
        }
        for (int i =0 ;i<num.length;i++){
            for (int j = i+1;j<num.length-1;j++){
                if (num[i]>num[j]){
                    int temp = num[j];
                    num[j] = num[i];
                    num[i] = temp;
                }
            }
        }
        System.out.println("选择排序用时"+(System.currentTimeMillis()-current_time));
        current_time = System.currentTimeMillis();
        HeroNode heroNode =new HeroNode();
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) (Math.random() * 10000);
        }
        for (int n : num) {
            heroNode.add(n);
        }
        System.out.println("二叉树"+(System.currentTimeMillis()-current_time));
    }
}
