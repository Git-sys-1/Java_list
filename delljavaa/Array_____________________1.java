package delljavaa;
import java.util.Scanner;
class Ni{
   private  int id ;
    private String name ;
   public String SetName(){
     return name;
   }
    void j(){
        System.out.println(name);
    }
    public Ni(int ID,String NAme){
        id= ID;
        name= NAme;
        System.out.println(id +"\n"+name);

    }

}
public class  Array_____________________1 {
    public static void main(String[] args) {
        Ni Nikhil = new Ni(23, "dkfd");
        Scanner sc = new Scanner(System.in);
        // int b= sc.nextInt();
        int[] a = {34, 34, 67, 56};
        int min;
        for (min = 0; min < a.length; min++) {
            a[min] = sc.nextInt();
        }
        // min = a[0];
        int j;
        for (int i = a[3]; i >= a[1]; i++) {
            if (min < a[i]) {
                min = a[i];


                System.out.println(a[i]);
            }

        }
        //System.out.println(min);
        // Nikhil.name = "Nikhil";

    }}

