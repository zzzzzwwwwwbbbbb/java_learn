package HashSet;

import java.util.*;

public class test{
    public static void main(String[] args) {
        String arr[] = new String[100];
        for (int i = 0; i<arr.length;i++){
            arr[i] = addRandomArray(2);
        }
        System.out.println(Arrays.toString(arr));
        HashSet<String> hashSet = new HashSet<>();
        HashSet<String> hashSet1 = new HashSet<>();
        for (String str:arr) {
            if (!hashSet.add(str)){
                hashSet1.add(str);
            }
        }
        System.out.println("重复的字符串有"+hashSet1.size()+"分别是：");
        for (String s:hashSet1) {
            System.out.println(s);
        }
        }

    public static String addRandomArray(int n){
        int totalcase = 62;
        StringBuffer stringBuffer = new StringBuffer();
        Random random = new Random();
        for (int i = 0 ; i<n;i++){
            int ran = random.nextInt(totalcase);
            if (ran<10){
                stringBuffer.append((char) (ran+'0'));
            }else if (ran<36){
                stringBuffer.append((char) (ran-10+'A'));
            }else if (ran<62){
                stringBuffer.append((char) (ran-36+'a'));
            }
        }
        return stringBuffer.toString();
    }
}
