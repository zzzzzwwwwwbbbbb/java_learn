package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class connectionPooL {
    List<Connection> connections = new ArrayList<>();
    int size;

    public connectionPooL(int size) throws SQLException {
        this.size = size;
        init();
    }

    public void init() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false";
        String user = "root";
        String password = "123456";
        for (int i = 0; i < size; i++) {
            Connection connection = DriverManager.getConnection(url, user, password);
            connections.add(connection);
        }
    }

    public synchronized Connection getConnection() throws InterruptedException {
        while (connections.isEmpty()){
            this.wait();
        }
         Connection connection =connections.remove(0);
        return connection;
    }

    public synchronized void returnconnection(Connection connection){
        connections.add(connection);
        this.notify();
    }
}
