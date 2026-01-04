package jdbc_MySql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc3_delete {
    public static void main(String[] args)throws Exception{
        String email = "n";
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc3_db","root","Root@123");
        PreparedStatement pre = connection.prepareStatement("delete from register where email=?");
        pre.setString(1,email);
        int t = pre.executeUpdate();
    if(t>0){
        System.out.println("Success");

    }else {
        System.out.println("fail");
    }
    }
}
