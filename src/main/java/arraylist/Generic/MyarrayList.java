package arraylist.Generic;

import java.util.ArrayList;

public class MyarrayList  {
    ArrayList<Hero> heroes = new ArrayList<>();
    public void add_heroAnditem(Object object){
        heroes.add((Hero) object);
    }

    @Override
    public String toString() {
        return "MyarrayList{" +
                "arrayList=" + heroes +
                '}';
    }
}
