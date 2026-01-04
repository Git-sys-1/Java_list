package delljavaa;
import java.util.Scanner;
class so{
    int salary ;
    String name;
    public void SetName(String n ){
        name = n;
    }
    public void print(){
        System.out.println(salary);
        System.out.println(name);
    }

}

public class pree {
    static void f(){
        System.out.println("i am the Future");
    }
    static int h(int a,int b){
        int j;
        j = a+b;
        System.out.println(j);
        return j;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        pree obj  = new pree();


        so ni = new so();
        ni.name="Nikhil";
        ni.print();
        System.out.println(ni.name);
        f();
        int x= 3443;
        int y = 343434;
        int c = h(x,y);
        int [] z = {2323,36,34,23,67};
        int ss= sc.nextInt();
        int zz[]= new int[ss];
        for(int i= 0;i< zz.length;i++){
            zz[i] = sc.nextInt();

        }
        int sum;
        for(int i=0 ;i<zz.length;i++){
            System.out.println(zz[i]);
         //   sum += zz[i];

        }

        System.out.println(zz[1]);
       // System.out.println(c);


    }
}
