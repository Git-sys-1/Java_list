package delljavaa;
import java.util.Scanner;
class dell1{
   private int education;
    private  int age;
    private String name;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEducation() {
        return education;
    }


    public void list(){
        System.out.println("your Name"+name);
        System.out.println("your age"+age);
        System.out.println("your Education"+education);
    }
    public dell1(int myage ,String myName){
        age = myage;
        name = myName;

    }
}
class b extends dell{
}
public class prectice {
    static int a(int a,int b){
        return 0;
    }
    static void foo(){
        System.out.println("you are not okay ");
    }
    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
      //  float aq= 43;
        Boolean b1 = sc.hasNextInt();
        System.out.println(b1);
        dell1 a = new dell1(23,"Nikhil" + " Verma" + " df"+ "bg" );
        System.out.println(a.getAge());
        System.out.println(a.getName());

        //System.out.println();
   /* dell1 a = new dell1();
    int c = sc.nextInt();
    a.name= "Nikhil";
    a.age =c;
    a.education=12;
    a.list();
    foo();*/
    }
}
