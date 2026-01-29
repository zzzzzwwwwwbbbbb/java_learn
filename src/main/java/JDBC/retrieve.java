package JDBC;

import java.sql.*;

public class retrieve {
    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
                "root",
                "123456");
             Statement statement = connection.createStatement()){
            String name = "dashen";
            String password = "thisispassword";
            String sql = "select count(*) from hero";
            //String sql = "select * from user where name = '"+name+"'and password = '"+password+"'";
            ResultSet rs = statement.executeQuery(sql);
            /*if (rs.next())
                System.out.println("账号密码正确");
            else
                System.out.println("账号密码错误");*/
            int total = 0;
            while (rs.next()){
                total = rs.getInt(1);
            }
            //System.out.printf("表hero共有%d条数据",total);
            list(0,5);
            System.out.println("%n");
            list(5,5);
            System.out.println("%n");
            list(10,5);
            System.out.println("%n");
            list(15,5);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void list(int start,int count) throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
                "root",
                "123456");
             Statement statement = connection.createStatement()){
            String sql = String.format("select * from hero limit %d,%d",start,count);
            statement.execute(sql);
            ResultSet rs = statement.getResultSet();
                while (rs.next()) {
                    int id = rs.getInt(1);// 可以使用字段名
                    String name = rs.getString(2);// 也可以使用字段的顺序
                    float hp = rs.getFloat("hp");
                    int damage = rs.getInt(4);
                    System.out.printf("%d\t%s\t%.0f\t%d%n", id, name, hp, damage);
                }
            }
        }
    }
