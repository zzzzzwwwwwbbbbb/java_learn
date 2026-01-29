package org.example.learn2;

import sun.security.jca.GetInstance;

public class Item {
    private Item() {
    }

    private static Item Instance;

    public static Item getInstance() {
        if (Instance == null) {
            Instance = new Item();
        }
        return Instance;
    }
}
