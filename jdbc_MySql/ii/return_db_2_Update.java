package jdbc_MySql.ii;

import java.sql.*;

public class return_db_2_Update {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/db_2_update";
    public static final String name = "root";
    private static final String password = "Root@123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection(url, name, password);
            Statement statement = connection.createStatement();
            //USE FOR CREATE ROW DATA------------
           String query = String.format("INSERT INTO studentupdate(name,age,marks) VALUES('%s', %d, %f)", "Rajat", 23, 90.5);
            //USE FOR UPDATE ROW DATA------------
         //  String query = String.format("UPDATE studentupdate SET marks= %f WHERE id = %d", 85.5 , 1);

            // String query = "DELETE FROM studentupdate WHERE id = 2"; //use for delete
            int rowsaffected = statement.executeUpdate(query);
            if (rowsaffected > 0) {
                System.out.println("no problem");
            } else {
                System.out.println("problem");
            }
            /*  String query2 = String.format("UPDATE studentupdate SET age = %d WHERE id = %d", 20 , 1);
            int rowsaffected2 = statement.executeUpdate(query2);
            if (rowsaffected2 > 0) {
                System.out.println("no problem");
            } else {
                System.out.println("problem");
            }*/
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }}
}


            /*ResultSet resultSet = statement.executeUpdate(query);
            while (resultSet.next()){
                int id  = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                int marks = resultSet.getInt("marks");
                System.out.println("id : "+id);
                System.out.println("name : "+name);
                System.out.println("age : "+age);
                System.out.println("marks :"+marks);
            }


        }catch (SQLException e){
            System.out.println(e.getMessage());
        }*/


