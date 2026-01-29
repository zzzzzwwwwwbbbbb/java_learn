package JDBC;

import java.sql.*;
import java.util.Collection;

public class testPool {
    public static void tradition() throws InterruptedException {
        String url = "jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false";
        String user = "root";
        String password = "123456";
        Thread threads[] = new Thread[100];
        for (int i =0;i<100;i++){
            String sql = "insert into item values (null,?,?)";
            Thread thread = new Thread("thread"+i){
                public void run(){
                    try (Connection connection =DriverManager.getConnection(url,user,password);
                         PreparedStatement preparedStatement = connection.prepareStatement(sql)){
                        preparedStatement.setString(1,"name");
                        preparedStatement.setInt(2,100);
                        preparedStatement.executeUpdate();
                    }catch (SQLException e){
                        e.printStackTrace();
                    }
                }
            };
            thread.start();
            threads[i] = thread;
        }
        for (Thread t:threads) {
            t.join();
        }
    }
    public static void Pool() throws SQLException, InterruptedException {
        connectionPooL connectionPooL = new connectionPooL(10);
        Thread threads[] = new Thread[100];
        for (int i =0;i<100;i++){
            Thread thread = new Thread(){
                public void run(){
                    try {
                        Connection connection = connectionPooL.getConnection();
                        Statement statement = connection.createStatement();
                        statement.execute("insert into item values (null,name,100)");
                        connectionPooL.returnconnection(connection);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
            thread.start();
            threads[i] = thread;
        }
        for (Thread t:threads) {
            t.join();
        }
    }

    public static void main(String[] args) throws SQLException, InterruptedException {
        long cruent_time = System.currentTimeMillis();
        tradition();
        System.out.println("tradition"+(System.currentTimeMillis()-cruent_time));
        cruent_time = System.currentTimeMillis();
        Pool();
        System.out.println("pool"+(System.currentTimeMillis()-cruent_time));
    }
}
