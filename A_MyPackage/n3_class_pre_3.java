package A_MyPackage;
interface lastEdu{

   void ert(int e);
}
class pre implements lastEdu{
    public void ert(int e){
        System.out.println(e);
    }

    public String classe(){
        return "bye";
    }
    private int age;
    private String name;
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    pre(int age, String name){
        this.name = "Nikhil";
        this.age = 34;

    }
}
/*class prec{
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String name;
    int id;
    public void setage(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }

}*/
public class n3_class_pre_3 {
    static void joke(){
        System.out.println("are you a joke");
    }
    static int condition(int a,int b){
        int z=(a+b);
        return z;
    }
    public static void main(String[] args){
     /*   prec no1 = new prec();
        no1.setName("Harsh");
        no1.setage(5);
        no1.id =34;
        System.out.println(no1.getAge());
        System.out.println(no1.getName());
         System.out.println(no1.id);*/
      pre scholl  = new pre(56,"nj");
      scholl.ert(45);
     // scholl.setAge(78);
//scholl.setName("ravi");


        System.out.println(+scholl.getAge()+scholl.getName());
        joke();
        System.out.println(condition(34,45));


    }

}
