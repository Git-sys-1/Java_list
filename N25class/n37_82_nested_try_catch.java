package N25class;

import java.util.Scanner;

public class n37_82_nested_try_catch {
    public static void main(String[]args) {
        int[] meth = new int[5];
        meth[0] = 56;
        meth[1] = 23;
        meth[2] = 45;
        meth[3] = 56;
        meth[4] = 156;
        Scanner sc = new Scanner(System.in);
        boolean t = true;
        while (t) {
            System.out.println("Enter Your array index");
           int ind = sc.nextInt();
            System.out.println("Enter that you want to devide");
            int devide = sc.nextInt();
            try {
                System.out.println("i am a first try -1");



                try{ System.out.println("I am a second try" + meth[ind]);
                    System.out.println("I am a second try" + meth[ind] / devide);
                    t=false;

            } catch(ArrayIndexOutOfBoundsException e){
                    System.out.println(e+"level 2");

                }
            } catch (Exception e) {
                System.out.println("i am exception of level 1");
                System.out.println(e);
            }
        }
System.out.println("Now YOu Are Right");
    }
}
