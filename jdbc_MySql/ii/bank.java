package jdbc_MySql.ii;

import java.sql.*;
import java.util.Scanner;

public class bank {
    public static final String url = "jdbc:mysql://127.0.0.1:3306/bank";
    public static final String name = "root";
    public static final String password = "Root@123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        try {
            Connection connection = DriverManager.getConnection(url, name, password);
            String debit_query = "UPDATE data SET Balance =  balance - ?  WHERE accountNumber = ?";
            String credit_query = "UPDATE data SET Balance =  balance + ?  WHERE accountNumber = ?";
            PreparedStatement debitPreparedStatement = connection.prepareStatement(debit_query);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(credit_query);
            Scanner sc= new Scanner(System.in);
            System.out.println("Enter a minimum balance want in account");
            Double amount = sc.nextDouble();

            debitPreparedStatement.setDouble(1, amount);
            debitPreparedStatement.setInt(2, 101);
            creditPreparedStatement.setDouble(1, amount);
            creditPreparedStatement.setInt(2, 102);
//            if(isSufficient(connection,101, amount)) {
//                int affectedrow1 = debitPreparedStatement.executeUpdate();
//                int affectedrow2 = creditPreparedStatement.executeUpdate();
//            }else {
//                System.out.println("insufficient  Balance");
//            }
            int affectedrow1 = debitPreparedStatement.executeUpdate();
               int affectedrow2 = creditPreparedStatement.executeUpdate();



        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    static boolean isSufficient(Connection connection, int accountNumber, Double amount) {
        try {
            String query = "SELECT Balance FROM data WHERE accountNumber = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, accountNumber);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                double current_balance = resultSet.getDouble("Balance");
                if (amount > current_balance) {
                    return false;
                }
            } else {
                return true;
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;

    }
}


