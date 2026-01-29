package JDBC;

import java.sql.*;

public class RETURN_GENERATED_KEYS {
    public static void main(String[] args) {
        String sql = "insert into hero values(null,?,?,?)";
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false",
                "root",
                "123456");
             PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, "xinye");
                preparedStatement.setFloat(2, 300.0f);
                preparedStatement.setInt(3, 40);
                preparedStatement.execute();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            while (resultSet.next()){
                int id = resultSet.getInt(1);
                System.out.println("新加入一条数据获取id为："+id);
                int index = id-1;
                String sql1 = "delete from hero where id ="+index;
                PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
                preparedStatement1.execute();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
