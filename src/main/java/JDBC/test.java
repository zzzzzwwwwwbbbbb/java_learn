package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class test {
    public static void main(String[] args) throws SQLException {
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
                "root",
                "123456");
        Statement statement = connection.createStatement()){
            for (int i =0; i<100;i++) {
                String sql = "insert into hero values(null,"+ "'英雄" + i + "'" + "," + 300+i + "," + 50+i + ")";
                statement.execute(sql);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        }
        public static void execute(String sql){
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
                "root",
                "123456");
        Statement statement = connection.createStatement()){
            statement.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        }
    }
