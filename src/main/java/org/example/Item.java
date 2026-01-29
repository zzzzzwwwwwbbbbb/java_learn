package org.example;

import javax.naming.Name;
import java.io.OutputStream;

public class Item {
    String name;
    int price;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String tostring() {
        return name + price;
    }

    public void finalize() {
        System.out.println("当前对象正在回收");
    }

    public boolean equals(Object o){
        if (o instanceof Item) {
            Item i = (Item) o;
            return this.price == i.price;
        }
        return false;
    }


/*@Override
public String toString(){
    return "名称:"+name+",价格:"+price;
}*/
    public static void main(String[] args) {

       /* Item Hp = new Item();
        Hp.name="血瓶";
        Hp.price=50;

        Item shoe = new Item();
        shoe.name ="草鞋";
        shoe.price =300;

        Item sword = new Item();
        sword.name = "长剑";
        sword.price=350;*/
        Item item1 = new Item("血瓶",300);
        Item item2 = new Item("草鞋",300);
        Item item3 = new Item("长剑",350);

        System.out.println(item1.equals(item2));
        System.out.println(item1.equals(item3));
        System.out.println(item1.tostring());



    }
}
