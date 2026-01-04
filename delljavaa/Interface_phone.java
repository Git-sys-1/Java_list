package delljavaa;
import java.math.BigInteger;
import java.util.Scanner;

interface call{
    void number(BigInteger num);
    void sim(String name);
    }
interface android_app{
    void appNum(int i);
    void gmail(String mail);

}
class phone implements call,android_app{
   public  void number(BigInteger num){
        System.out.println("Your Mobile Number-->"+num);
    }

    public void sim(String name){
        System.out.println("Your operater Name-->"+name);
    }
      public void appNum(int i){
       System.out.println("Number of You Are USing-->"+i);
    }
    public void gmail(String mail){
        System.out.println("your Mail Id is--> "+mail);
    }
}
public class Interface_phone {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        phone tec = new phone();
        System.out.println("Enter Your Mobile Number");
        tec.number(sc.nextBigInteger(10));
        System.out.println("Enter the Number of Apps You Are USing");
        tec.appNum(sc.nextInt());
        System.out.println("Enter your Mail Id ");
        tec.gmail(sc.nextLine());
       System.out.println("Entre Your operater Name");
        tec.sim(sc.nextLine());


    }
}
