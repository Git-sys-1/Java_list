package N25class;
interface camera{
    void takeSnap();
    void recordVedio();
    void megaPix(int megapexil);
    default void USes(){
        System.out.println("This IS A Camera INterFace");
    }
}
interface wifi{
    void range(String Network);
    String[] getNetwork();
}
class cellPhone {
    public void callNumber(int phoneNUmber){
        System.out.println("Calling...."+phoneNUmber);
    }
    void pREview(int year){
        System.out.println("USer purana  Review"+year);
    }
}
class SmartPhone1 extends cellPhone implements camera,wifi {
    public void takeSnap(){
        System.out.println("Click The photo ");
    }
    public void recordVedio(){
        System.out.println("Record The Vedio");
    }
    public void range(String Network){
        System.out.println("your wifi RAnge");
    }
   public  void megaPix(int megapexil){
        System.out.println("Your Camera Is A :"+megapexil);
    }
   public String[] getNetwork(){
        System.out.println("GEtting List Network");
        String[] networkLIt={"Airtel","JIo","Vi"};
        return networkLIt;
    }

}
public class n28_DEfault_Mathod {
    public static void main(String[]args){
        SmartPhone1 Nokia = new SmartPhone1();
        Nokia.getNetwork();
        Nokia.megaPix(45);
        Nokia.USes();

    }
}
