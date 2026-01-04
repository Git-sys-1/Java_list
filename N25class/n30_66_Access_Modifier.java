package N25class;
class absmath{
    public int n= 34;
    private int qa= 23;
    int q = 34;
    protected  int m=45;

     void a(){
        System.out.println(n);
        System.out.println(qa);
        System.out.println(q);
        System.out.println(m);

    }
}
class l extends absmath{
    void a(){
        System.out.println(n);
//System.out.println(qa);
        System.out.println(q);
        System.out.println(m);
    }
}
public class n30_66_Access_Modifier {
    static void math(){

    }
    public static void main(String[]args){
       absmath m = new absmath();
       m.a();
       System.out.println(m.n);
      //  System.out.println(m.qa);
        System.out.println(m.q);
        System.out.println(m.m);
        l a = new l();

        a.a();
    }
}
