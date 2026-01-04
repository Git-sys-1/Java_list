package java_prectice_Experiment;
import java.util.Scanner;
class train1{
    int salary;
    int age;
    String name;
    public  int getSalary(){
        return salary;
    }
    }



public class classMethod {
    static int g(int a){
        int sum = 0;
        for(int i =1;i<10;i++){
           sum = sum +i*a;
        }
        return sum;
    }
    static void se(){
        System.out.println("hrllo");

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        train1 raj = new train1();
        System.out.println(raj.salary);
        System.out.println(raj.name);
      /*  float a = sc.nextInt();
        float b = sc.nextInt();
         float c = sc.nextInt();
        float sum = (a + b + c) / 3.0f;
      //  System.out.println(sum);

        int l =34;
        System.out.println(g(l));
se();
g(5);*/
   /*     int number, i, j;
       // sc = new Scanner(System.in);

        System.out.print(" Please Enter any Number : ");
        number = sc.nextInt();

        for(i = number; i < 10; i++)
        {
            for(j = 1; j <= 10; j++)
            {
                System.out.print(i +"  *  " + j + "  =  " + i * j);

            }
            System.out.println("================");
        }
        int t,z,x;
        t = sc.nextInt();
        for(z=t; z<10; z++){
            for(x=1; x<=10 ;x++){
                System.out.println(z+" * "+x+"="+z*x);
            }
            System.out.println("<><>><>><><><><><><<>");
        }*/
        se();
    }
}


