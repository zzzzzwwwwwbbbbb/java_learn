package Number;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Calendar {
     public static SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
    public static void main(String[] args) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        Date date = calendar.getTime();
        System.out.println("今天是"+ format(calendar.getTime()));
        calendar.setTime(date);
        calendar.add(java.util.Calendar.MONTH,2);
        calendar.set(java.util.Calendar.DATE,-3);
        System.out.println(format(calendar.getTime()));
    }
    public static String format(Date time){
        return simpleDateFormat.format(time);
    }
}