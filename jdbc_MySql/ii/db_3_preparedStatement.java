package jdbc_MySql.ii;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Queue;

public class db_3_preparedStatement {
    public static final String url = "jdbc:mysql://127.0.0.1:3306/db_2_update";
    public static final String name ="root";
    public static final String password = "Root@123";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection(url,name,password);
            String query = "INSERT INTO studentupdate(name,age,marks) VALUES(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,"Ankita");
            preparedStatement.setInt(2,20);
            preparedStatement.setDouble(3,85.65);
            int roeEffect = preparedStatement.executeUpdate();
            if(roeEffect >0){
                System.out.println("no problrm ");
            }else {
                System.out.println("problem");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
