package hashcode;

import java.io.ObjectOutputStream;
import java.util.HashMap;

public class test extends MyHashMap implements IHashMap{
    public static void main(String[] args) {
        System.out.println("=== 测试1: 基本功能测试 ===");
        MyHashMap map = new MyHashMap();

        // 添加键值对
        map.put("name","zhang");
        map.put("age", 25);
        map.put("score", 95.5);
        map.put("isStudent", true);
        map.put("address", "北京市海淀区");

        // 获取值
        System.out.println("name: " + map.get("name"));
        System.out.println("age: " + map.get("age"));
        System.out.println("score: " + map.get("score"));
        System.out.println("isStudent: " + map.get("isStudent"));
        System.out.println("address: " + map.get("address"));

        // 测试更新
        System.out.println("\n=== 测试更新 ===");
        map.put("name", "李四");
        System.out.println("更新后 name: " + map.get("name"));

        // 测试不存在的key
        System.out.println("\n=== 测试不存在的key ===");
        System.out.println("不存在的key: " + map.get("country"));
    }
}
