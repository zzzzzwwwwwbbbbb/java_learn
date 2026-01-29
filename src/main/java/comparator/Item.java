package comparator;

public class Item implements Comparable<Item>{
    String name;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public Item() {
    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }

    @Override
    public int compareTo(Item anotheritem) {
        if (price<anotheritem.price)
            return 1;
            else
        return -1;
    }

    int price;
}
