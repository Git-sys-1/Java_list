package javagroup;
import java.util.Scanner;
public class n11_for_each_loop27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("chose a count from 0 to 4");
        int a = sc.nextInt();
        if (a < 5) {
            int mark[] = {45, 46, 23, 231, 90};
            System.out.println(mark[a]);
            System.out.println("hh");

            String[] name = {"harry", "nikhil", "NI", "HEllo", "jj"};
            System.out.println(name[a]);
            for (int i = 0; i <= mark.length; i++) {
                System.out.println(i);

            }
            System.out.println("mark elements are");
            //for each loop
            for (int element : mark) {
                //  System.out.println("mark elements are");
                System.out.print(element + ", ");
            }
        }
        else {
            System.out.println("You are chosing wrong number");
        }
    }
}
