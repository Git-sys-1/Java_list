package jdbc_MySql.ii;

import java.sql.*;

public class returnSql {
    private static final String url= "jdbc:mysql://127.0.0.1:3306/db_1";
    private static final  String name="root";
    private static final  String password="Root@123";
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.out.println(ex.getMessage());

            //  throw new RuntimeException(ex);
        }
        try {
            Connection connection = DriverManager.getConnection(url,name,password);
            Statement statement = connection.createStatement();
            String query = "select * from student";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()){
                int id = resultSet.getInt("id");
                int name = resultSet.getInt("name");
                int age = resultSet.getInt("age");
                 double marks = resultSet.getDouble("marks");
                System.out.println("id : "+id);
                System.out.println("name : "+name);
                System.out.println("age : "+age);
                System.out.println("Marks : "+marks);

            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }





}
