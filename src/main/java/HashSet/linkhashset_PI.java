package HashSet;

import java.util.*;

public class linkhashset_PI {
    public static void main(String[] args) {
        LinkedHashSet linkedHashSet = new LinkedHashSet<>();
        String str = String.valueOf(Math.PI).replace(".","");
        System.out.println(str);
        for (int i = 0 ;i<str.length();i++){
            linkedHashSet.add(str.charAt(i));
        }
        System.out.println(linkedHashSet);

    }
}
