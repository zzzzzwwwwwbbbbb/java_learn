package comparator;

import java.util.Comparator;
import java.util.TreeSet;

public class treeset {
    public static void main(String[] args) {
        Comparator<Integer> resersecomparator = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2.compareTo(o1);
            }
        };
        TreeSet<Integer> treeSet = new TreeSet<>(resersecomparator);
        treeSet.add(10);
        treeSet.add(100);
        treeSet.add(1000);

        System.out.println(treeSet);
    }
}
