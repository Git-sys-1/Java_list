package delljavaa;
import java.util.Scanner;

/*class pre1{
    Scanner sc = new Scanner(System.in);
    int salary;
    String name;
    public String getName(){
        System.out.println(name);
        return name;
    }
    public void setName(String n){
        name= n;
    }
}*/
public class precc {
    public static int logic(int x,int y){
        int z;
        if (x>y){
            z=x+y;
        }
        else{
            z=x*y;
        }
       // System.out.println(z);
        return z;}
        static void  om(int g){
        int s =0;
        for(int i= 1;i<=10;i++){
            System.out.printf("%d * %d= %d ",g,i,i*g );
        }

    }

    public static void main(String[]args){
//        Scanner sc = new Scanner(System.in);
//        pre1 nikhil = new pre1();
//        nikhil.name = "Nikgil";
//        nikhil.setName("Abhi");
//      nikhil.getName();
        //method
    int a= 23;
    int b= 5;
    int c= logic(a,b);
        System.out.println(c);
    om(8);



    }
}
