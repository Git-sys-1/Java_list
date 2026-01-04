
package jdbc_MySql;

import java.sql.SQLException;
import java.sql.*;
//import static java.lang.Class.forName;
//java.lang.Class<
public class jdbc1 {
   private static final String url = "jdbc:mysql://localhost:3306/jdbc_db";
   private static final String username = "root";
   private static final String password = "Root@123" ;
    public static void main(String[] args)throws Exception {
        // Connection connection = DriverManager.getConnection(url,username,password);


        // System.out.println("Sucessfull");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException q) {
            System.out.println(q);
        }
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            //  DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","Root@123");
            PreparedStatement pre = connection.prepareStatement("insert into register values('Riya','23','Riya123@gmail.com','Female')");
            //   System.out.println("Sucessfull");
            try {
                int i = pre.executeUpdate();
                if (i > 0) {
                    System.out.println("Sucess");
                } else {
                    System.out.println("fail");
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());


            } }catch (SQLException q) {
                System.out.println(q);
            }


    }}
