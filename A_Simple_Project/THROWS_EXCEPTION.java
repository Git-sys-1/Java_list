package A_Simple_Project;

import java.util.Scanner;

class throwss extends Exception{
   public String toString(){
        return "too String";
    }
    public String getMessage(){
       return "get Message Exception";
    }
}
public class THROWS_EXCEPTION extends throwss{
    public static void main(String[] args)  {
            Scanner sc  = new Scanner(System.in);
            int a= sc.nextInt();
            int b= 0;
//int c= a/
            if(a<90) {
                try {
                    System.out.println(a / b);
                    throw new throwss();
                } catch (Exception e) {
                    System.out.println(e.toString());
                    System.out.println(e.getMessage());
                    e.toString();
                    e.getMessage();
                }
            }
        }
        }



