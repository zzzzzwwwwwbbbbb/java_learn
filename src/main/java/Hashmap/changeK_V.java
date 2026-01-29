package Hashmap;

import java.util.*;

public class changeK_V {
    public static void main(String[] args) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("adc", "物理英雄");
        hashMap.put("apc", "魔法英雄");
        hashMap.put("t", "坦克");
        System.out.println(hashMap);
        hashmap_resever(hashMap);
    }
    public static void hashmap_resever(HashMap<String,String> hashMap){
        List key_list = new ArrayList<>(hashMap.keySet());
        List value_list = new ArrayList<>(hashMap.values());
        HashMap<String,String> hashMap_re = new HashMap<>();
        for (int i = 0 ;i<hashMap.size();i++){
            hashMap_re.put((String) value_list.get(i), (String) key_list.get(i));
        }
        System.out.println(hashMap_re);
    }
}
