package N25class;
abstract class Base2{
    //This is A Constructor
    public Base2(int a, int b){
        System.out.println("MAIn BAse 2 KA Constructor hun");
    }
    public Base2(){

        System.out.println("MAIn BAse2 ist class KA super Constructor hun");
    }
    //This is A Method
    public void aa(){
        System.out.println("i am a a class constructor");
    }

    public void first(){
        System.out.println("HEllo MAIn Bade 2 ka method hun ");
    }
    abstract void Abhii();
    abstract void Abhi2();
    abstract void Nik();
    abstract void nj(int a);
    public void hg(){}
    abstract void Base2(int a, int b);
}
class child2 extends Base2{
    void Base2(){
        System.out.println("i am The Constructor from Base2 Class In A Child2(Second class) Class");
    }



    child2(int a,int b){
    super(23,24);
        System.out.println(a+b);
    }
    child2(){

    }
void nj(int a){
        
}
    public void Nikh(int x,int c){

        System.out.println("hi");
    }
    @Override
    public void aa(){
        System.out.println("I am the B Class Constructor");
    }
    void Abhii(){
        System.out.println("I am A Child Abstract");


    }
    public void Abhi2(){
        System.out.println("Second");

    }
    public void Nik(){
        System.out.println("THird ");
    }

     void Base2(int a, int b){
        System.out.println(a+b);
    }
}
public class n26_53_Abstract {
    public static void main(String[]args){
       // Base2  a= new Base2();
        child2 aa= new child2(34,34);
        aa.Base2(2,23);
        aa.aa();
        aa.Base2();
        int f =34;
        aa.Nikh(34,45);
        String str = "hello";
        System.out.println(f+str);

    }
}
