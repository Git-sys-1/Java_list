package Experiment_and_practice_Set;
class rectangle1{
    //int parameter;
    int Base;
    int length;
    rectangle1(){
        System.out.println("HEllo THIs IS A Base Constructor");
    }
    rectangle1(int l){
        System.out.println("iTs a Parameter Constructor");
        this.length=l;
    }
    int Area(int length,int Base){
        int i = length * Base;
        return i;
    }
}
class Cuboid extends rectangle1{
    int Height;
    int Breast;
    Cuboid(int l,int h,int b){
        super(l);
        System.out.println("This is a Cuboid Class reference");
        this.Height = h;
        this.Breast=b;

    }
}
public class n_06_52_pre10 {
    public static void main(String []args){
        rectangle1 n= new rectangle1();
        Cuboid nn= new Cuboid(23,23,23);
       // nn.Area(23,23);
        System.out.println(nn.Area(34,34));
    }
}
