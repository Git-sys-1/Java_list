package delljavaa;

import java.util.Scanner;

public class practice_finally {
    public static void code(){
        Scanner input = new Scanner(System.in);
        int a = 10;
        for (int i = 0; i < 5; i++){
            System.out.print("Enter value of b: ");
            int b = input.nextInt();
            try{
                int c = a/b;
                System.out.println(a+ "/" +b+ " = " +c);
                break;
            }
            catch (Exception e){
                System.out.println("Exception occured");
            }
            finally{
                System.out.println("End of the program...\n");
            }
        }
    }

    public static void main(String[] args) {
        code();
    }
}
