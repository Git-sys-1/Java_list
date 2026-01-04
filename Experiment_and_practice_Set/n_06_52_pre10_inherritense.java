package Experiment_and_practice_Set;
//Creat A class Circle and use Inheritance to Make another class Cylinder From It;
class Circle{
   public int Radius;
Circle(int r){
    System.out.println("I am a Circle Parameter Constructor");
    this.Radius=r;
}
  /*  public int getRadius() {
        return Radius;
    }

    public void setRadius(int radius) {
        Radius = radius;
    }*/

    public double Area(){
        return Math.PI*Radius*Radius;
    }

}
class Cylinderr extends Circle {
public int Heigth;
Cylinderr(int r,int h){
    super(r);
    System.out.println("I am cylinder Parameter Constructor");
    this.Heigth=h;
}
    public double Area(){
    return 2*Math.PI*this.Heigth*this.Radius*this.Radius;
}
}
public class n_06_52_pre10_inherritense {
    public static void main(String[]args){
     //   Circle c = new Circle(23);
        Cylinderr cc= new Cylinderr(23,2);
        cc.Area();

    }
}
