package jdbc_MySql.ii;

import java.sql.*;

public class db_4_ {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/db_2_update";
    public static final String name = "root";
    private static final String password = "Root@123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection(url, name, password);
            String query = "SELECT marks FROM studentupdate WHERE id = ? ";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, 1);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                Double marks = resultSet.getDouble("marks");
                System.out.println("marks : "+marks);
            } else {
                System.out.println("PROBLEM");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
