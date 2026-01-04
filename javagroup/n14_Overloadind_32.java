package javagroup;

public class n14_Overloadind_32 {
    static void  foo(){
       System.out.println("hello") ;
    }
    // a and b are parameters;
    static void foo(int a){
     System.out.println("this is a"+a)  ;
    }
    static void  change(int a){
        a = 425;
    }
    static void change1 (int [] arr){
        arr[0] = 34;
        arr[1]= 54;
    }
    static void telljoke(){
        System.out.println("this is a great day");

    }
    public static void main (String[]args) {
       // int b= 45;
        //Arguments are Actual like b= 808 where =808 is Argument
        int b =808;
        change(b=89);
        System.out.println(b);
        telljoke();
        int[] method = {23, 67, 86, 54, 34, 46};
        for (int e:method){
            System.out.print(e+" ");
        }

        System.out.println( "\nAfter change method is == "+method[1]+method[0]);

       // int b
        int c= 89;
        foo();
        foo(45);
        int[] me = {23, 67, 86, 54, 34, 46};
        int sum = 0;
        for(int i=0;i<me.length;i++){
            sum = sum+me[i];
            System.out.println(me[i]+"+="+sum);

        }
        int[] mee = {23, 67, 86, 54, 34, 46};
        int dec ;


         }

        }







