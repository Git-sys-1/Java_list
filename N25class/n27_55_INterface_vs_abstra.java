package N25class;
interface Bicycle{
    int a= 45;
    void horn();

    void Speed(int a);
    void Break (int b);
}
interface quality{
    void use(int s);
}
class avonBicycle implements Bicycle,quality{

   public  void horn(){
       System.out.println("i");
    }
    int b = 34;
   public  void Speed(int a){
       b= b-a;
        System.out.println("Speeed of "+b);
    }
     public void Break(int b){
       System.out.println("Break ");
    }

    @Override
    public void use(int s) {
        System.out.println("hello");
    }
}
public class n27_55_INterface_vs_abstra {
    public static void main(String[]args){
        avonBicycle NikhilCycle = new avonBicycle();
        NikhilCycle.Break(45);
        NikhilCycle.horn();
        NikhilCycle.Speed(56);
        NikhilCycle.use(45);
       // Bicycle b= new avonBicycle();
        //YOu Cannot MOdify or Change Properties in Interface as they are Final
       // NikhilCycle.a=23;.
        //YOu Can creat Properties IN interfaces
        System.out.println(NikhilCycle.a);

    }
}
