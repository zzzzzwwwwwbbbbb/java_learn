package Number;

import java.util.Scanner;

public class str {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String string = scanner.nextLine();
        char [] chars = string.toCharArray();
        for (int i = 0 ; i <chars.length; i ++){
            if (Character.isUpperCase(chars[i])||Character.isDigit(chars[i])){
                System.out.println(chars[i]);
            }
        }
    }
}
