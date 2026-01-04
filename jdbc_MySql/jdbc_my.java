package jdbc_MySql;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbc_my {
    private static  final String url = "jdbc:mysql://localhost:3306/jdbc4_db";
    private static final String name = "root";
    private static final String password = "Root@123";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(Exception e){
        System.out.println(e.getMessage());
    }
try {
    Connection connection = DriverManager.getConnection(url,name,password);
   // PreparedStatement pre = connection.prepareStatement();
}catch (SQLException e){
    System.out.println(e.getMessage());
}


}}
