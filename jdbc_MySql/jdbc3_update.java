package jdbc_MySql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class jdbc3_update {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your name");
        String name1 = sc.nextLine() ;
        System.out.println("Your age");
        String age = sc.nextLine();
        System.out.println("Enter Your Email");
        String email= sc.nextLine();
        System.out.println("Your Gender");
        String gender = sc.nextLine();
        Class.forName("com.mysql.cj.jdbc.Driver");
       /* email = "raj@gmial.com";
        name1 = " Raghav ";*/

      //  Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc3_db","root","Root@123");
        PreparedStatement pre = connection.prepareStatement("insert into register values(?,?,?,?)");
        pre.setString(1,name1);
        pre.setString(2,age);
        pre.setString(3,email);
        pre.setString(4,gender);
        int i = pre.executeUpdate();
        if(i>0){
            System.out.println("Sucess");
        }else{

            System.out.println("fail");
        }

    }
}
