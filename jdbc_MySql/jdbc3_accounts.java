package jdbc_MySql;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class jdbc3_accounts {
    public static void main(String[] args){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){

                System.out.println(e.getMessage());
            }
        try {


            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc3_db", "root", "Root@123");

            String debit_query = "UPDATE accounts set balance - ? WHERE account_number=?";
            String credit_query = "UPDATE accounts set balance -? WHERE account_number=?";
            PreparedStatement preparedStatement_debit = connection.prepareStatement(debit_query);
            PreparedStatement preparedStatement_credit = connection.prepareStatement(credit_query);
            preparedStatement_debit.setDouble(1, 500);
            preparedStatement_debit.setInt(2, 101);
            preparedStatement_credit.setDouble(1, 1);
            preparedStatement_credit.setInt(2, 102);
            int i = preparedStatement_credit.executeUpdate();
            int y = preparedStatement_debit.executeUpdate();
            if (i > 0) {
                System.out.println("Sucess");
            } else {

                System.out.println("fail");
            }
            if (y > 0) {
                System.out.println("Sucess");
            } else {

                System.out.println("fail");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
}
