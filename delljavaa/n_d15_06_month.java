package delljavaa;

import java.util.Scanner;
import java.util.Calendar;
import java.util.TimeZone;

public class n_d15_06_month {
    public static void main(String []args){
//        Calendar cl = Calendar.getInstance();
//        System.out.println(cl.getCalendarType());
//        System.out.println(cl.getTimeZone());
        Calendar cl = Calendar.getInstance();
        System.out.println(cl.getCalendarType());
        System.out.println(cl.getTimeZone().getID());
        System.out.println(cl.get(Calendar.DATE));
        System.out.println(cl.get(Calendar.MINUTE));
        System.out.println((cl.get(Calendar.HOUR_OF_DAY)+":"+cl.get(Calendar.MINUTE)+":"+cl.get(Calendar.SECOND)));
        for(int i=1 ;i<10;i++){
            System.out.println(TimeZone.getAvailableIDs()[i]);
        }
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        while (i<10){
            System.out.println(i);
            i++;
        }
        do{
            System.out.println(i);
            i++;
        }while(i<1);
      /*  Scanner sc = new Scanner(System.in);
        int u = sc.nextInt();

        while(u<20) {
            switch (u) {
                case (18):
                    System.out.println("hi");
                    break;
                case (17):
                    System.out.println("fkgfk");
                    break;

            }
            System.out.println("ki");
        }
*/
                Scanner input=new Scanner(System.in);

        while (true) {
            int selection = input.nextInt();
            if (selection < 100) {
                System.out.println(selection);
            }
        }

    }
}
