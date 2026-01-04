package delljavaa;
import java.util.Scanner;
import java.time.LocalDate;
enum Level{
    EASY,
    MORDRATE,
    HARD

}
public class EENNUM {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
            LocalDate myObj = LocalDate.now(); // Create a date object
            System.out.println(myObj); // Display the current date
        String str = sc.nextLine();
        Level gamee= Level.HARD;
        System.out.println(gamee);
    }
}
 // import the LocalDate class

