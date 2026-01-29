package JDBC;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ItemDao implements DAO {
    static  String url ="jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false";
    static String user = "root";
    static String password = "123456";

    public Connection connection() throws SQLException {
        return DriverManager.getConnection(url,user,password);
    }

    @Override
    public void add(Item item) {
        String sql = "insert into item values(null,?,?)";
        try (Connection connection = connection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setString(1,item.name);
            preparedStatement.setInt(2,item.price);
            preparedStatement.executeUpdate();
            ResultSet resultSet = preparedStatement.getGeneratedKeys();
            if (resultSet.next()){
                item.id = resultSet.getInt(1);
                System.out.println("插入新数据的id为:"+item.id);
            }
            System.out.println("插入成功");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Item item) {
        String sql = "update item set name = ?,price = ? where id = ?";
        try (Connection connection = connection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,item.name);
            preparedStatement.setInt(2,item.price);
            preparedStatement.setInt(3,item.id);
            preparedStatement.executeUpdate();
            System.out.println("更新完成");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "delete from item where id=?";
        try (Connection connection = connection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            connection.setAutoCommit(false);
            preparedStatement.setInt(1,id);
            while (true){
                System.out.println("是否要对该数据进行删除Y/N");
                Scanner scanner = new Scanner(System.in);
                String s = scanner.nextLine();
                if (s.equalsIgnoreCase("y")){
                    preparedStatement.executeUpdate();
                    connection.commit();
                    System.out.printf("已经对%d进行删除",id);
                    break;
                }else if (s.equalsIgnoreCase("n")){
                    System.out.println("您已经拒绝删除");
                    break;
                }else {
                    System.out.println("请输入Y/N");
                    continue;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Item get(int id) {
        String sql = "select  * from item where id = ?";
        try (Connection connection = connection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            Item item = new Item();
            if (resultSet.next()){
                item.name = resultSet.getString("name");
                item.price = resultSet.getInt("price");
                System.out.printf("%d的数据信息为name:%s,price:%d",id,item.name,item.price);
            }
            return item;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Item> list() {
        String sql = "select * from item";
        try (Connection connection =connection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            List<Item> list_all = new ArrayList<>();
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Item item = new Item();
                item.id = resultSet.getInt("id");
                item.name = resultSet.getString("name");
                item.price = resultSet.getInt("price");
                list_all.add(item);
            }
            for (Item i:list_all) {
                System.out.println(i);
            }
            return list_all;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Item> list(int start, int count) {
        String sql = "select * from item limit ?,?";
        try (Connection connection =connection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1,start);
            preparedStatement.setInt(2,count);
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Item> list_limit = new ArrayList<>();
            while (resultSet.next()){
                Item item = new Item();
                item.id = resultSet.getInt("id");
                item.name = resultSet.getString("name");
                item.price = resultSet.getInt("price");
                list_limit.add(item);
            }
            for (Item i: list_limit) {
                System.out.println(i);
            }
            return list_limit;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {
        Item item = new Item();
        ItemDao itemDao = new ItemDao();
        item.name = "暴风大剑";
        item.price = 1300;

        //itemDao.add(item);
       // itemDao.get(3);
        //itemDao.delete(1);

      //  itemDao.list();

      /*  item.price = 1200;
        itemDao.update(item);*/
        itemDao.list(0,5);
    }
}
