package stream;

import java.io.File;
import java.util.Scanner;

public class system_in {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入类的名称");
        String str_class = scanner.next();
        System.out.println("请输入属性类型");
        String str_propertyType = scanner.next();
        System.out.println("请输入属性名称");
        String str_propertyName = scanner.next();
        System.out.println("替换后的内容:");
        replace(str_class,str_propertyType,str_propertyName);
    }
    public static void replace(String str_class,String str_propertyType,
                               String str_propertyName){
        String s = "public class @class@ {\n" +
                "    public @type@ @property@;\n" +
                "    public @class@() {\n" +
                "    }\n" +
                "    public void set@property@(@type@  @property@){\n" +
                "        this.@property@ = @property@;\n" +
                "    }\n" +
                "      \n" +
                "    public @type@  get@property@(){\n" +
                "        return this.@property@;\n" +
                "    }\n" +
                "}";
        s=s.replaceAll("@class@",str_class);
        s=s.replaceAll("@type@",str_propertyType);
        s=s.replaceAll("@property@",str_propertyName);
        System.out.println(s);
    }
}
