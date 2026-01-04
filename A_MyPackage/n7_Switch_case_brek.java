package A_MyPackage;

import java.util.Scanner;

public class n7_Switch_case_brek {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Enter number fro Switch Case");
        int user = sc.nextInt();
        switch(user){
            case 3:
                System.out.println("hi");
                break;
            case 23:
                System.out.println("by");
    }
    //Swutch case
        System.out.println("Enter Number for Time");
        int time = sc.nextInt();
        String result =
                (
                        time < 18
                )

                        ?
                        "Good day."
                        :
                        "Good evening.";
        System.out.println(result);
        int time2 = sc.nextInt();
        String result2 =(
           time2 < 23
        )
        ? "Good you are guess less number"
                : "bad";
        System.out.println(result2);


    }
}
