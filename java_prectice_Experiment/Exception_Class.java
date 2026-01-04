package java_prectice_Experiment;

import java.util.Scanner;

class ab extends  Exception{
    public String toString(){
       return "you are Wrong 23";
    }
    public String getMessage(){
        return "you are Wrong";
    }
}
public class Exception_Class {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        if (input < 9) {
            try {
                throw new ab();
//               throw new RuntimeException("ji");
            } catch (Exception e) {

               System.out.println(e.toString());
               System.out.println(e.getMessage());
                e.printStackTrace();
            }

        }
    }
}
