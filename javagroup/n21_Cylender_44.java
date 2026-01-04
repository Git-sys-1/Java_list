package javagroup;
class Cylinder1{
private int Radius;
private int height;
public int getRadius(){
    return Radius;
    }
    public void setRadius(int radius){
    Radius = radius;
    }
    public int getHeight(){
    return height;
    }
    public void setHeight(int Height){
    height = Height;
    }
}
public class n21_Cylender_44 {
    static void fi(){
        System.out.println("HEllko");
    }
    static int  a(int a,int b){
        int z;
        if(a<b){
            z=a+b;
            System.out.println(z);
        }
        else{
          z= a*b;
            System.out.println(z);
        }
        return z;

    }
    public static void main(String[] args) {
        fi();
        int x= 23;
        int y = 45;
        int c = a(x,y);
        Cylinder1 Ne = new Cylinder1();
        Ne.setHeight(444);
     Ne.setRadius(565);
        System.out.println(Ne.getHeight());
        System.out.println(Ne.getRadius());

    }
}