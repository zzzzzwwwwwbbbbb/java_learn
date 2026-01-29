package arraylist.Generic;

public class Item extends Hero{
    public String name;

    public Item() {
    }

    public Item(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
