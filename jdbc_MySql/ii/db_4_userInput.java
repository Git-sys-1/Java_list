package jdbc_MySql.ii;

import java.sql.*;
import java.util.Locale;
import java.util.Queue;
import java.util.Scanner;

public class db_4_userInput {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/db_3_userInput";
    public static final String name = "root";
    private static final String password = "Root@123";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        //using statement method ---------------------
        /*
        try {
            Connection connection = DriverManager.getConnection(url,name,password);
            Statement statement = connection.createStatement();
            while (true){
                Scanner sc =  new Scanner(System.in);
                System.out.println("Enter your name ");
                String name = sc.nextLine();
                System.out.println("Enter your age");
                int age = sc.nextInt();
                System.out.println("Enter your marks");
                Double marks = sc.nextDouble();
                System.out.println("Enter more data (Y/N)");
                String choise = sc.next();
                String query = String.format("INSERT INTO studentB(name,age,marks) VALUES('%s',%d,%f)",name,age,marks);
               statement.addBatch(query);
                if(choise.toUpperCase().equals("N")){
                    break;
                }
            }
            int [] arr = statement.executeBatch();
            for(int i = 0;i< arr.length;i++){
                if(arr[i] == 0){
                    System.out.println("Query : "+i+" Not Executed");
                }
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
*/
        try {
            Connection connection = DriverManager.getConnection(url,name,password);
            String query = "INSERT INTO studentB(name,age,marks) VALUES(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            Scanner sc =  new Scanner(System.in);
            while (true){

                System.out.println("Enter your name ");
                String name = sc.nextLine();
                System.out.println("Enter your age");
                int age = sc.nextInt();
                System.out.println("Enter your marks");
                Double marks = sc.nextDouble();
                System.out.println("Enter more data (Y/N)");
                String choice = sc.next();
                preparedStatement.setString(1, name);
                preparedStatement.setInt(2, age);
                preparedStatement.setDouble(3, marks);
                preparedStatement.addBatch();
                if(choice.toUpperCase().equals("N")){
                    break;
                }
            }
            int [] arr = preparedStatement.executeBatch();
            for(int i = 0;i< arr.length;i++){
                if(arr[i] == 0){
                    System.out.println("Query : "+i+" Not Executed");
                }
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }}