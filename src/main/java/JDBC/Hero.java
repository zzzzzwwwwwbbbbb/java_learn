package JDBC;

import com.mysql.cj.protocol.Resultset;
import com.mysql.cj.protocol.ResultsetRow;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Hero {
    public  int id;

    public Hero(int id, String name, float hp, int damage) {
        this.id = id;
        this.name = name;
        this.hp = hp;
        this.damage = damage;
    }

    public Hero() {
    }

    @Override
    public String toString() {
        return "Hero{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", hp=" + hp +
                ", damage=" + damage +
                '}';
    }

    public  String name;
    public  float hp;
    public  int damage;
    static  String url ="jdbc:mysql://localhost:3306/javalearn?characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false";
    static String user = "root";
    static String password = "123456";


    // 把一个Hero对象插入到数据库中
    public static void add(Hero h){
        String insert_sql = "insert into hero values(null,?,?,?)";
        try (Connection connection = DriverManager.getConnection(url,user,password);
             PreparedStatement preparedStatement = connection.prepareStatement(insert_sql,Statement.RETURN_GENERATED_KEYS)){
            preparedStatement.setString(1, h.name);
            preparedStatement.setFloat(2,h.hp);
            preparedStatement.setInt(3,h.damage);
            preparedStatement.executeUpdate();
            ResultSet resultset = preparedStatement.getGeneratedKeys();
            if (resultset.next()){
                h.id = resultset.getInt(1);
            }
            System.out.println("插入完成生成主键为"+h.id);
            System.out.println("插入完成");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //把这个Hero对象对应的数据删除掉
    public static void delete(Hero h){
        String delete_sql = "delete from hero where id = ?";
        try (Connection connection = DriverManager.getConnection(url,user,password);
        PreparedStatement preparedStatement = connection.prepareStatement(delete_sql)){
            preparedStatement.setInt(1,h.id);
            preparedStatement.execute();
            System.out.println("删除完毕");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //更新这条Hero对象
    public static void update(Hero h){
        String update_sql = "update hero set damage = ? ,hp = ? ,name = ? where id = ?";
        try (Connection connection = DriverManager.getConnection(url,user,password);
        PreparedStatement preparedStatement = connection.prepareStatement(update_sql)){
            preparedStatement.setInt(1,h.damage);
            preparedStatement.setFloat(2,h.hp);
            preparedStatement.setString(3,h.name);
            preparedStatement.setInt(4,h.id);
            preparedStatement.executeUpdate();
            System.out.println("更新完成");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    //把所有的Hero数据查询出来，转换为Hero对象后，放在一个集合中返回
    public static List<Hero> list(){
        String select_sql = "select * from hero";
        try (Connection connection = DriverManager.getConnection(url,user,password);
        PreparedStatement preparedStatement = connection.prepareStatement(select_sql)){
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Hero> list = new ArrayList<>();
            while (resultSet.next()){
                Hero hero =new Hero();
                hero.id = resultSet.getInt("id");
                hero.name = resultSet.getString("name");
                hero.hp = resultSet.getFloat("hp");
                hero.damage = resultSet.getInt("damage");
                list.add(hero);
            }
            for (Hero h:list
                 ) {
                System.out.println(h);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Hero hero = new Hero();
        hero.name="小牛3";
        hero.hp = 100.0f;
        hero.damage = 20;
        //add(hero);
        //delete(hero);
        /*hero.damage = 1000;
        update(hero);*/
        list();
    }
}
