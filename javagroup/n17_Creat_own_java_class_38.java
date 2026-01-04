package javagroup;
class Employee{

    int id ;
    String Name ;
 int salary;
public void print(){

    System.out.println(id);
    System.out.println(Name);
    System.out.println(salary);
}
}
public class n17_Creat_own_java_class_38 {
    public static void main(String[] args){
    Employee nikhil = new Employee();
    Employee Abhi = new Employee();
    //Setting Atributes
    Abhi.id = 3423;
    Abhi.Name= "abhi";
    Abhi.salary =  332;
   nikhil.id = 23;
    nikhil .salary=23323;
///printing The Attributes
    System.out.println(nikhil.id);
    nikhil.Name= "Nikhil";
    nikhil.print();
    Abhi.print();

}
}