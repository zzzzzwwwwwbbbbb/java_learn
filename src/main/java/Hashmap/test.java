package Hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class test {
    static List<hero> arraylist = new ArrayList<>();
    public static void add() {
       for (int i = 0; i < 3000000; i++) {
           int num = 1000 + (int) (Math.random() * 9000);
           arraylist.add(new hero("hero-" + num));
       }
   }
    public static void method_for(){
        for (int j = 0 ; j<arraylist.size();j++){
            String name = arraylist.get(j).name;
            try {
                int num1 = Integer.parseInt(name.split("-")[1]);
                if (num1 == 5555){
                    System.out.println("找到元素"+name+"在"+j);
                }
            }catch (Exception e){

            }
        }
    }

    public static void method_hasjMap(){
        HashMap<String,List<hero>> hashMap = new HashMap<>();
        for (hero hero:arraylist){
            String hero_name = hero.name;
            if (!hashMap.containsKey(hero_name)){
                hashMap.put(hero_name,new ArrayList<>());
            }
            hashMap.get(hero_name).add(hero);
        }
        long current_time ;
        current_time = System.currentTimeMillis();
        List<hero> find_hero =hashMap.get("hero-5555");
        for (hero h : find_hero){
            System.out.println(h);
        }
        System.out.println(System.currentTimeMillis()-current_time);
        }

    public static void main(String[] args) {
        add();
       /*long cuurent_time ;
        cuurent_time = System.currentTimeMillis();
        method_for();
        System.out.println(System.currentTimeMillis()-cuurent_time);*/
        method_hasjMap();
    }
}
