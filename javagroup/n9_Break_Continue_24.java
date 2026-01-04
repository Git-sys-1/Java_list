package javagroup;
import java.util.Scanner;
public class n9_Break_Continue_24 {
    /*static void foo(){
        System.out.println("shut up");
    }
    static int logic(int a,int b){

        int j = a+b;
        System.out.println(j);
        return 0;

    }*/
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       /* int  z = sc.nextInt();
        int y = sc.nextInt();
        int x = logic(z,y);
        foo();
System.out.println("d");
        System.out.println("hello");  */
        // break (for loop)-----------------------------------
    /*    int a = sc.nextInt();
       for (int i = a; i < 10; i++) {
          //  System.out.println(i);
            System.out.println("java is great -------"+   i);

            if (i == 6) {
                System.out.println("ending");
                break;

            }
        }*/
        // using break for while loop-----------------------------------------
   /*  int i = 0;
        while (i <= 10) {
            if (i == 8) {
                System.out.println("ending");
                break;
            }
            System.out.println(i);
            System.out.println("java is great");
            i++;
            System.out.println(i);

            }
*/
            //using break do while loop---------------------------------------------------
   /*    int i = 0;
        do {
            System.out.println(i);
            System.out.println("java is great");
            if (i == 10) {
                System.out.println("ending");
                break;
            }
            i++;
        }while (i < 6) ;*/
            //using continue do while loop--------------------------------------------
      /*  int i = 0;
        do {

            if (i == 3) {
                System.out.println("ending");
                break;
            }
            i++;
        }while (i < 16) ;
        System.out.println(i);
        System.out.println("java is great");
*/
            //forloop using continue+____________------------------------------------
                   int b = sc.nextInt();
                 for (int i =b;i<=10;i++){
                     if (i >= 5) {
                         System.out.println("start loop ------------ " +i);
                         continue;
                     }
                             System.out.println(i);
                     System.out.println("end");
                         }
                         }
//  continue using while loop----------------------------------------------------------
  /*      int i = 0;
        while (i <= 10) {
            if (i == 7){
                i++;
                System.out.println("he");
                continue;
            }
            System.out.println(i);

            System.out.println("java is great");
            i++;
            continue;

        }
           // if (i == 7) {
               // System.out.println("ending");
               // System.out.println(i);
i++;*/
        }





