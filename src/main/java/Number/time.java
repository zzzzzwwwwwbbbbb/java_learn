package Number;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class time {
    public static void main(String[] args) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss ");
        Date start_time = new Date("1995/1/1 0:0:0");
        Date end_time = new Date("1995/12/31 23:59:59");
        String str = simpleDateFormat.format(start_time);
        System.out.println(str);
        System.out.println(start_time);
        Random random = new Random();
        long middle =  end_time.getTime()-start_time.getTime();
        Date date = new Date((long) (start_time.getTime()+random.nextDouble()*middle));
        System.out.println(date);
        String str1 = "2016/01/05 12:12:12";
            try {
                Date date1 = simpleDateFormat.parse(str1);
                System.out.println(date1.toString());
            } catch (ParseException e) {
                e.printStackTrace();
            }

    }
}
