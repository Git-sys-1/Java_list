package java_prectice_Experiment;
import java.util.Scanner;
/*class ni{
    int salary;
    String n;
    public int Asalary(){
        return salary;
    }
}*/
public class precdel {
    public static int star(int s){
        if(s>=10){
            return s+star(s-1);
        }
        else{
            return s;
        }
    }
    public static void main(String[] args) {
        System.out.println( star(11));
        /* ///1 ouestion
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Array length");
        int a = sc.nextInt();
        int[] m = new int[a];
        int l = m.length;
        for (int i = 0; i < l; i++) {
            m[i] = sc.nextInt();
            /*for (int j = 0; j <= i; j++) {
                System.out.println(m[j]);
            }*/

//        }
       /* for (int i = 0; i <= l; i++) {

            System.out.println(m[i]);
        }
        for(int e:m){
            System.out.println(e);
        }
*/
    }
    }

