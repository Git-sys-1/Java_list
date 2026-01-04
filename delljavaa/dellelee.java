package delljavaa;
import java.util.Scanner;
class nice{
    int a ;
    int b;
    String A;


}




public class dellelee {
    public static int a(int a,int b){
        System.out.println(a+b);
        return 0;
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();
        int []t= new int[s];
        for(int i = 0;i<t.length;i++){
            t[i]= sc.nextInt();

        }
        for(int i= 0;i<t.length;i++){
            System.out.println(t[i]);
        }

        System.out.println("HEllo my name is nikhil verma ");
        int qq = 23;
        int bb = 23;

        int a = sc.nextInt();
        int  b = 34;
        int c = a+b ;
        String n = sc.nextLine();

       // int c= a-b;
        char ss = 'w';
        switch(ss){
            case 'w':
                System.out.println("you hav=d type rigth");
            break;
            case 'r':
                System.out.println("go........");
                break;
        }
        switch(a){
            case 18:
            System.out.println("You are Experienced");
            break;
            case 23:
                System.out.println("youre Ready to job"); break;
            case 50: System.out.println("You Have to retire");
                break;
            default:System.out.println("Enjoy Your Life");
        }
        if(a<b){
            System.out.println(c);
        }
        else if(a==b){
            System.out.println(a+b);
        }
        else {
            System.out.println(a*b);


        }

        int y= sc.nextInt();
        System.out.println("multification of "+y);
       // int j= 2;
        for(int i =0;i<=10;i++){

            System.out.println(y+"*"+i+"="+y*i);
        }
    /*    int j=0;
        int i = y*j;
        while(i<=100){
         /*   if(i==2){
                System.out.println("ending loo");
                break ;
            }
            if(i==3){
                System.out.println("coontinue");
                continue;
            }
            System.out.println(i);
            i++;
        }*/
        int k = 1;
        do{
            System.out.println(k);
            System.out.println("hi");
            k++;
        }while(k<5);
        int j= 340;
        int kp = 10;
        if(kp>=5&&j>=89){
            System.out.println(kp+j);
            System.out.println("youre failed");

        }
else{
    System.out.println("out");
        }
    }
}
