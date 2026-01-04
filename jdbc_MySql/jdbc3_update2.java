package jdbc_MySql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc3_update2 {
    public static void main(String[] args)throws Exception {
     String   email = "raj45@gmial.com";
      String  name1 = " Raghav ";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc3_db","root","Root@123");
        /// using for update----------------------------------
        PreparedStatement pre1 =   connection.prepareStatement("update register set email=? where name=?");

        pre1.setString(1,email);
        pre1.setString(2,name1);
        int n = pre1.executeUpdate();
        if(n>0){
            System.out.println("sucess");
        }else{
            System.out.println("fail");
        }
        connection.close();
    }
}
