package A_MyPackage;
interface ni {
    String name();
}
class an implements ni {
    private int age;
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        this.age = age;

    }

    public an(){
        System.out.println(" i am a class");
    }
    public String name() {
        System.out.println(" hello");
        return "byee";
    }
}
public class ggggggt {
    public static void jokes() {
        System.out.println("You are funny ");
    }

    public static int result(int a, int b) {
        int z;
        if (a < b) {
            System.out.println("this time a is lesser than b" + a * b);
             z= a+b;
        } else {
            System.out.println("this time b is lesser than a" + a + b);
            z= a*b;
        }
        return z;
    }





   /* public static int n(int a) {
        if (a == 1) {
            return 1;
        }
            return a + n(a - 1);
    }
    static int re(int z) {
        if (z == 1) {

            return 1;


        }
        return z + re(z - 1);

    }
*/

        public static void main (String[]args){
            an abhi = new an();
            System.out.println(abhi);
            abhi.setAge(90);
            abhi.name();
            System.out.println(abhi.getAge());
            result(23, 34);
            int q= 45;
            int w = 456;
            int y = result(q,w);
            System.out.println(y);
            System.out.println(result(23, 56));
            //int j= n(9);
            jokes();

            // System.out.println(j);
        }
    }
