package Number;

public class stringbuffer {
    public static void main(String[] args) {
        String str = "";
        long time1 =System.currentTimeMillis();
        for (int i = 0 ; i<10000 ; i++){
            String s1 = char8.randomString(1);
            String s = str + s1;
        }
        long time2 =System.currentTimeMillis();

        StringBuffer stringBuffer = new StringBuffer();
        long time3 =System.currentTimeMillis();
        for (int i = 0 ;i<10000;i++){
            String s2 = char8.randomString(1);
            stringBuffer.append(s2);
        }
        long time4 = System.currentTimeMillis();
        System.out.println(time4-time3);
        System.out.println(time2-time1);
    }
}
