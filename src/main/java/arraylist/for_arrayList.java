package arraylist;

import arraylist.Generic.Hero;
import org.omg.CORBA.IRObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class for_arrayList {
    public static void main(String[] args) {
        ArrayList heros = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            heros.add(i, new Hero("hero " + i));
        }
        System.out.println(heros);
        Iterator<Hero> iterator = heros.iterator();
        while (iterator.hasNext()){
            if (0==Integer.parseInt(iterator.next().name.split(" ")[1])%8){
                iterator.remove();
            }
        }
        System.out.println(heros);
    }
}