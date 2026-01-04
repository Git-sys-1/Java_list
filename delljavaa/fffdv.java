package delljavaa;
import java.util.Scanner;
public class fffdv {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a<=5) {
            for (int i = 1; i <= 10; i++) {
                int sum = a * i;
                System.out.println(sum);
            }
        }
        else{
            System.out.println("eroe");
        }
    }


}
