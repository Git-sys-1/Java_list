package A_MyPackage;
public class n5_Method {
    //Method
    static void joke(String Joke){
        System.out.println(Joke);
    }
    static int group(int a , int b){
        int z;
        if(a<b){

            System.out.println("a is Small that's why we add"+(z=a+b));
        }else{
            z= a-b;
            System.out.println("b is small that's why we minus"+z);
        }
        return z;
    }
    public static void main(String[]args){
        int x= 34;
        int y= 45;
        int d = group(x,y);
        joke("Any work is not big or small");

    }
}
