package delljavaa;
class excep extends Exception{
    @Override
    public String toString() {
        return "i am a class exception";
    }
}
public class throw_throws_prec {
    public static double s(int a ,int b)throws Exception{
        if(b==0){
           // throw new Exception("Shut u-p");
            throw new excep();
        }
        double as = a/b;
        return as;
    }

    public static void main(String[] args) {
        try {
            double ss= s(34,0);
            System.out.println(ss);
        }catch (Exception e){
           e.printStackTrace();
        }



    }
}
