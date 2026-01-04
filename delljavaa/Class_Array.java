package delljavaa;
import java.util.Scanner;
class ab{
    int age;
    String Name;
    public ab(int i){
        int z =34;
        int j= z-i;
        System.out.println(j);
    }
    public void setAge(int Age){
        age = Age;
    }
    public int getAge(){
        return age;
    }
}
public class Class_Array {
    public static void main (String [] args){
        ab Nik= new ab(45);
        Nik.setAge(23);
        System.out.println(Nik.getAge());
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your range");
        int k = sc.nextInt();
        int[] a= new int [k];
        for(int i=0;i<a.length;i++){
            a[i]= sc.nextInt();
        }
              int sum=0;
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
           sum = sum  +a[i];
        }
        System.out.println(sum);


    }
}
