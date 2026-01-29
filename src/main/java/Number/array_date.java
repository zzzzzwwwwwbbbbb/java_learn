package Number;

import java.lang.reflect.Array;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class array_date {
    public static void main(String[] args) {
        String date[] = new String[9];
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date from = new Date("1970/01/01 00:00:00");
        Date to = new Date("2000/12/31 23:59:59");
        for (int i = 0 ;i<date.length;i++){
            long middle = to.getTime() - from.getTime();
            double date_new = from.getTime()+Math.random()*middle;
            Date date1 = new Date((long) date_new);
            String date_new_sdf = sdf.format(date1);
            date[i]=date_new_sdf;
        }
        System.out.println(Arrays.deepToString(date));
        String dateBysort = sortByhms(date);
        System.out.println(dateBysort);
    }
    public static String sortByhms(String date[]){
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HHMMSS");
        for (int i = 0 ; i<date.length-1;i++){
            for (int j = 0;j<date.length-1-i;j++){
                long value_i = Long.parseLong(simpleDateFormat.format(date[j]));
                long value_j = Long.parseLong(simpleDateFormat.format(date[j+1]));
                if (value_i>value_j){
                    String temp[] = new String[]{date[j + 1]};
                    date[j+1] = date[j];
                    date[j] = Arrays.toString(temp);
                }
            }
        }
        return date[1];
    }

}
