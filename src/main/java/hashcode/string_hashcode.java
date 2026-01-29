package hashcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class string_hashcode {
    public static int hashcode(String s) {
        if (s.length() == 0) {
            return 0;
        } else {
            int total = 0;
            for (char c : s.toCharArray()) {
                //int num = Integer.parseInt(String.valueOf(c));
                total += c;
            }
            int result = total * 23;
            if (result > 1999) {
                result = result % 2000;
            } else if (result < 0) {
                result += (result * 2);
            }
            return result;
        }
    }

    public static List<String> get_hashcode() {
        List<String> arraylist = new ArrayList<>();
        int totalChar = 62;
        for (int i = 0 ;i<100;i++){
            int str_lenth = (int) ((Math.random() * 9) + 2);
            StringBuffer stringBuffer = new StringBuffer();
            for (int m = 0; m < str_lenth; m++){
                int random = new Random().nextInt(totalChar);
                char result;
                if (random < 10) {
                    result = (char) ((random) + '0');
                } else if (random < 36) {
                    result = (char) (random - 10 + 'A');
                } else {
                    result = (char) (random - 36 + 'a');
                }
              //  sc[m] = result;
                stringBuffer.append(result);
            }
            System.out.println(stringBuffer);
            String str = new String(String.valueOf((int) (Math.random() * 9) + 2));
            System.out.println(hashcode(str));
           arraylist.add(str);
        }
        return arraylist;
    }
}
