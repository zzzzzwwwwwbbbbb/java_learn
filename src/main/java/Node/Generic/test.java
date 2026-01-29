package Node.Generic;

import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args) {
        int num[] = new int[]{5,37,68,12,10,66,88,99,77};
        MyNode<Integer> myNode = new MyNode<>();
        for (int c:num) {
            myNode.add(c);
        }
        System.out.println(myNode.values());
    }
}
