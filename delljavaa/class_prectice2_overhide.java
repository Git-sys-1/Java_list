package delljavaa;
class over{
    int a ;
    String b;
   public  void overe(){
        System.out.println("f");
    }
    over(){
        System.out.println("hu");
    }
   //  over(int a){
     //    System.out.println("hello");
   //  }
}
class Deriveover extends over{
    @Override
    public void overe(){
        System.out.println("hello");
    }
    void over(){
        System.out.println("ji");
    }
    Deriveover(int a,int b){
      //  super(8);
        System.out.println(a+b);
//    Deriveover(int r, int t){
//        System.out.println("F");
//    // void over(){
       // System.out.println("g");


    }

}
public class class_prectice2_overhide {
    public static void main(String[]args){
        Deriveover ji = new Deriveover(43,67);
        ji.overe();
        //ji.over();

    }
}
