package N25class;
@FunctionalInterface
interface p
{
  void ready();
//  void ready2();

 }

 class annotation extends phone{
  @Override
public void  greet(){
   System.out.println("tnis is not a new phomr");
  }
  // @Deprecated
  public int sum(int a , int b ){
   return a+b;
  }
}
public class n50_108_Annotation {
// @SuppressWarnings ("deprecation")

  public static void main (String[]rags){
   annotation an = new annotation();
   an.greet();
   an.music();
   an.sum(344,4);
  System.out.println( an.sum(3,43));
  }
}
