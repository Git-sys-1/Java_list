package java_prectice_Experiment;

import org.w3c.dom.ls.LSOutput;

class Employe1{
    int salary;
    String name;
   public int getSalery(){
       return salary;

    }
    public String getName (){
       return name;

    }
    public void  setName(String n){
       name = n;
        System.out.println(name);
    }
    public void print(){

        System.out.println(getSalery()) ;
        System.out.println(getName());


    }
}

public class n6_pr_8_own_java_class {
    public static void main(String[]args){
        Employe1 nikhil= new Employe1();
       nikhil.salary= 2300;
       nikhil.name= "Nikhil";
        System.out.println( nikhil.getSalery());

      //  System.out.println(nikhil.getSalery()) ;

      // System.out.println(nikhil.getName());
      //  nikhil.print();
       // nikhil.setName(nikhil.name);


    }

}
