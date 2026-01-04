package N25class;

import java.util.Scanner;

class negativeradiusException extends Exception{
    @Override
    public String toString(){
        return "radius can not negative";
    }
    public String getMessage(){
        return "This is a Message";
    }
}
public class n39_84_throw_vs_Throws {
    public static double area(int r)throws  negativeradiusException{
        if(r<0){
            throw new negativeradiusException();
        }
        double result = Math.PI*r*r;
        return result;
    }
    public static int divide(int a, int b) throws ArithmeticException {
    int result = a / b;
    return result;
}
public static void main(String[]args){
    System.out.println("Enter the area you want to print");
    Scanner sc = new Scanner(System.in);
        try {
         /*   int c = divide(6,0);
            System.out.println(c);*/
            double ar = area(sc.nextInt());
            System.out.println(ar);
        }catch(Exception e){
            System.out.println("Exception");
        }

}
}
