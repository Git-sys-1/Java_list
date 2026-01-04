package java_prectice_Experiment;
import java.util.Scanner;
class M {
    private int id;
    private String name;
    public int getId() {
        return id;
    }
    public M() {
        id = 23333;
        name = "nihkil";

    }

    public void setId(int I) {
        id = I;
    }

    public String getName() {
        return name;
    }

    public void setName(String Name) {
        name = Name;
    }
}
public class class_GetSet {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);

        M Nikhil = new M();
     Nikhil.setId(23);
        System.out.println(Nikhil.getId());
       // Nikhil.setName(Namee);
        System.out.println(Nikhil.getName());
    }
}


