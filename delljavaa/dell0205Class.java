package delljavaa;
import java.util.Scanner;
class dell{
   private int id ;
    private String name;
public void pr(){
System.out.println("your name is :"+name);
System.out.println("your id is:"+id);
}
    public void setId(int Id){
        id = Id;
    }
    public int getId() {

    return id ;
    }
    public void setName(String Name){
        name=Name;
    }
    public String getName(){
        return name;
    }
    public dell(){
    id = 34;
    name = "dfngjbgj";
    System.out.println("dell");
        }
}

public class dell0205Class {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        //Use for print array String
         /*   int b =sc.nextInt();
        String []a= new String [b];
        for(int i =0;i<a.length;i++){
            a[i]=sc.nextLine();
        }
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);

        }*/

        dell n = new dell();

        //n.setId(55);
       // n.setName("NIkhil");
        System.out.println(n.getId()+n.getName());
        n.pr();
       // n.setName("NIkhil");
      //  System.out.println(n.getId());
      //  System.out.println(n.getName());

    }
}
