package Number;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class char8 {

    public static void main(String[] args) {
        String strings[] = new String[100];
        for (int i = 0 ;i<strings.length;i++){
            String randomString= randomString(2);
            char c[] = randomString.toCharArray();
            strings[i] = new String(c);
        }
        System.out.println(Arrays.deepToString(strings));
        int count = 0 ;
        ArrayList<String> coun = new ArrayList<>();
        for (int i = 0 ;i<strings.length;i++){
            for (int j = i+1 ; j<strings.length;j++){
                if (strings[i].equals(strings[j])){
                    count++;
                    coun.add(strings[i]);
                }
            }
        }
        System.out.println(count);
        System.out.println(coun);
    }

    public static String randomString(int n) {
        int totalChar = 62;
        char sc[] = new char[n];

        for (int i = 0; i < n; i++) {
            int random = new Random().nextInt(totalChar);

            char result;
            if (random < 10) {
                result = (char) ((random) + '0');
            } else if (random < 36) {
                result = (char) (random - 10 + 'A');
            } else {
                result = (char) (random - 36 + 'a');
            }
            sc[i] = result;
        }
        System.out.println(sc);
        return new String(sc);
    }
        }


