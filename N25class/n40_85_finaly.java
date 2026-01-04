package N25class;

public class n40_85_finaly {
    public static int fina(){

        try{
            int  a= 34;
            int b= 2;
            int c = a/b;
         //   System.out.println(c);
            return c;
        }catch(Exception e){
            System.out.println(e);
        }
        finally {
            System.out.println("hi");
        }

        return -1;
    }
    public static void main(String[]args){
       // fina();
        int f = fina();
        System.out.println(f);
      /*  int a = 23;
        int b= 0;
       try{
           int c= a/b;
           System.out.println(c);
       }catch (Exception e){
           System.out.println(e);
       }
       finally {
           System.out.println("I am in the finaly block");
       }
*/
        int a = 50;
        int b= 5;
        while(true){
            try {
                System.out.println(a/b);
            } catch(Exception e){
                System.out.println(e);
                break;
            }
            finally {
                System.out.println("I am A Finally Block  b == "+b);
            }
            b--;
        }
        try{
            System.out.println(5/0);
        }finally {
            System.out.println("finally");
        }
    }
}
