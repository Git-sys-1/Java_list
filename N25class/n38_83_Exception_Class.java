package N25class;

import java.util.Scanner;
import java.lang.ArithmeticException;

class myException extends  Exception{
    public String toString(){
        return "i am a string of Exception";
    }
    public String getMessage(){
        return "i am A Message Of Exception (getMessage)";
    }
}
public class n38_83_Exception_Class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a < 90) {
            try {
              //  throw new myException();
                throw new ArithmeticException("i am Arithmetic Exception");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println(e.toString());
                System.out.println(e);
                e.printStackTrace();

                System.out.println("Finished");

            }


            System.out.println("Finished");
        }
        System.out.println("you are out of thte box");

    }
}
