package Number;

import java.util.Random;

public class RandomChar {
    public static void main(String[] args) {
        int n = 5;
        int totalChar = 62;
        char sc[] = new char[5];

        for (int i  = 0 ; i< n ; i ++){
            int random  = new Random().nextInt(totalChar);

            char result ;
            if (random<10){
                result  = (char) ((random)+'0');
            }
            else if (random<36){
                result = (char) (random-10+'A');
            }else {
                result = (char) (random-36+'a');
            }
            sc[i] = result;
        }
        System.out.println(sc);
    }
}
