package util;

import java.util.List;

public class Add_data {
    public static void insert_final(List<Integer> list, String type, int total) {
        for (int i = 0; i < total; i++) {
            list.add(list.size(), i);
        }
    }

    public static void insert_mid(List<Integer> list, String type) {
        list.add((int) Math.ceil(list.size()), 5);
    }

    public static void insert_start(List<Integer> list, String type, int total) {
        for (int i = 0; i < total; i++) {
            list.add(0, i);
        }

    }
}
