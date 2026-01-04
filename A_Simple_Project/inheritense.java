package A_Simple_Project;
/*class a{
    int i ;
    String b;
    a(){
        System.out.println(" Iam A Base Constructor");
    }
    a(int x){
        System.out.println("Constructor from parent class");
    }
}
class s extends a{
    int y = 34;
    s(int x,int y){
        super(34);
        System.out.println(x+y);
    }
}
class d extends s{
    d(int x, int y){
        super(3,4);
    }
}*/
/// Dynamic method -------------------------------------------------------------
/*
class mphone {
   public void bat(){
        System.out.println("good battery");
    }
}
class New extends mphone{
  public void bat(){
        System.out.println("hello");
    }
}*/
//Abstract Method --------------------------------------------------------------
/*
abstract class abs {
    public void b(){
        System.out.println("I am from abs class");
    }
   abstract void  bb();
    abstract void cc();
    }
    class awc extends abs{
      void  bhbh(){
          System.out.println("byee");
      }
        public void b() {
            System.out.println(" i am a child");
        }

        @Override
        void bb() {
            System.out.println("class awc not from upper");
        }


        @Override
        void cc() {
            System.out.println("class aws");
        }
    }
    */
//interface----------------------------------------------------------
interface car{
    void hornn();
    int r=43;
    void speed(int x);
    void color(int y);
}
class mcar implements car{
    void add(){
        System.out.println("number is "+r);
    }
    public void hornn(){
        System.out.println(" new horn batter than old horn");
    }

    @Override
    public void color(int y) {
        System.out.println("color "+y+"red");
    }

    @Override
    public void speed(int x) {
        System.out.println("speed of a car "+x);
    }
}

public class inheritense {
    public static void main(String[] args) {
       // s cl = new s(23,4);
      /*  mphone phone = new New();
        phone.bat();
        ret ss= new ret();
        ss.z(56,34);*/
        // Abstract method
      /*  abs bh = new awc();
        awc bb = new awc();
        bh.b();
        bb.bhbh();
        bb.b();
        */
        //Interface
        mcar honda = new mcar();
        System.out.println(honda);
        honda.color(5);
        honda.hornn();
        honda.speed(400);
        System.out.println("");
        honda.add();



    }
}
