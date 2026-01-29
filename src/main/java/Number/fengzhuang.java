package Number;

import com.sun.org.apache.bcel.internal.generic.F2D;

import java.sql.SQLOutput;

public class fengzhuang {
    int i = 10;
    //基本类型转封装
    Integer it = new Integer(i);
    //封装转基本类型
    int getIt = it.intValue();
    //自动装箱
    Integer it1 = i;
    //自动拆箱
    int it2 = it;

    byte b =5;
    Byte aByte = b;

    byte b1 = aByte;

    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Byte.MAX_VALUE);

        float f = 3.14f;
        String f1 = String.valueOf(f);
        String str = "3.1a4";
        Float f2 = Float.parseFloat(str);
        System.out.println(f1);
        System.out.println(f2);

    }
}
