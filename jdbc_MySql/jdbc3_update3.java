package jdbc_MySql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class jdbc3_update3 {
    public static void main(String[] args)throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc3_db","root","Root@123");
        PreparedStatement pre = connection.prepareStatement("select * from register");
        ResultSet rs = pre.executeQuery();
        while(rs.next()){
            String name1 = rs.getString("name");
            System.out.println("Name :"+name1);
            String email1 = rs.getString("email");
            System.out.println("Email :"+email1);
            String age1 = rs.getString("age");
            System.out.println("Age  :"+age1);
            String grnder1 = rs.getString("gender");
            System.out.println("gender  :"+grnder1);
            System.out.println("------------------------------------");
        }
       // connection.close();

    }
}
