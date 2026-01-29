package JDBC;

import java.sql.*;
import java.util.Locale;
import java.util.Scanner;

public class test_commit {
    public static void main(String[] args) {
        String select_sql = "select id from hero limit 10";
        String sql = "delete from hero where id in (select Id from(select id from hero limit 10) as temp)";
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
                "root",
                "123456");
             PreparedStatement preparedStatement = connection.prepareStatement(select_sql);
             PreparedStatement preparestament_delete = connection.prepareStatement(sql)){
              ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                int id = resultSet.getInt("id");
                System.out.println("确定要删除第"+id+"元素?");
            }
            connection.setAutoCommit(false);
            preparestament_delete.execute();
            System.out.println("请输入Y（同意）/N（拒绝）");
            while (true){
                Scanner scanner = new Scanner(System.in);
                String c = scanner.nextLine();
                if (c.equalsIgnoreCase("Y")){
                    connection.commit();
                    System.out.println("删除成功");
                    break;
                }else if (c.equalsIgnoreCase("N")){
                    System.out.println("你终止了删除程序");
                    connection.rollback();
                    break;
                }else {
                    System.out.println("请输入Y（同意）/N（拒绝）");
                    continue;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
