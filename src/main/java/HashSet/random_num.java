package HashSet;

import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class random_num {
    public static void main(String[] args) {
        Random random = new Random();
        HashSet<Integer> hashSet = new HashSet<>();
        int coun =0;
        for (int i = 0 ;i<Integer.MAX_VALUE;i++) {
            if (hashSet.size() != 50) {
                int num = (int) (random.nextInt(9999));
                hashSet.add(num);
                coun++;
            }else break;
        }
        System.out.println(coun);
        System.out.println(hashSet);
    }
}
