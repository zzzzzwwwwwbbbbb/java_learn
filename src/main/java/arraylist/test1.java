package arraylist;

import arraylist.Generic.Hero;
import arraylist.Generic.Item;
import arraylist.Generic.MyarrayList;

import java.util.ArrayList;

public class test1 {
    public static void main(String[] args) {
        ArrayList arrayList = new ArrayList<>();
        arrayList.add(0,"hero1");
        String str = "hero1";
        System.out.println(arrayList.contains(str));

        MyarrayList myarrayList =new MyarrayList();
        myarrayList.add_heroAnditem(new Hero("yasuo"));
        myarrayList.add_heroAnditem(new Item("dd"));
        //myarrayList.add_heroAnditem(new jug("buff"));
        System.out.println(myarrayList);
    }
}
