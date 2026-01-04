package delljavaa;
class my_deprecated{
    @Deprecated
   public  void meth(){
        System.out.println("I am a Deprecated Method");
    }
}
public class Advance_Java {
    public static void main(String[]args){
        @SuppressWarnings("Depricated")
        my_deprecated d = new my_deprecated();
        d.meth();
    }
}
