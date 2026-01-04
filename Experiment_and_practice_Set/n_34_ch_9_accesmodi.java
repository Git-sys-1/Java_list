package Experiment_and_practice_Set;
class cylinder{
    // problem - 1
    private int height;
    private int radius;
    public  void setHeight(int height1){
        height = height1;
    }public int getHeight(){
        return height;
    }
    public void setRadius(int Radius){
        radius= Radius;
    }
public int getRadius(){
        return radius;
    }
    // problem - 2
    public double cylinder_surfaceArea() {
        //Surface area of cylinder is 2*3.14*r*h+2*3.14*r;
       // return 2*3.14*radius*radius+2*3.14*radius*height;
        return 2* Math.PI*radius*radius+2*Math.PI*radius*height;
    }
    public double volume(){
        return Math.PI*radius*radius*height;
    }

    public cylinder(int height, int radius) {
        this.height = height;
        this.radius = radius;
    }

    public cylinder(){

    }
}
//problem - 4 rectangle
class rectangle{
    private int length;
    private int breadth;

    public rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public int getLength() {
        return length;
    }

    public int getBreadth() {
        return breadth;
    }

    public rectangle(){
        this.length = 4;
        this.breadth=  5;
    }
}
public class n_34_ch_9_accesmodi {
    public static void main (String[]args){
        //prioblem - 1 cylender height
     /*
        cylinder mycylinder = new cylinder();
        mycylinder.setHeight(9);
        mycylinder.setRadius(9);
        System.out.println(mycylinder.getHeight());
        System.out.println(mycylinder.getRadius());
        System.out.println("volume of cylinder  :- "+mycylinder.volume());
        //problem - 2 surface Area Orf cylinder
        System.out.println("Surface Area of Cylinder :- "+mycylinder.cylinder_surfaceArea());
      */
        //problem-2
        /*
cylinder mycylinder1 = new cylinder(5,45);

*/
//problem -4
        rectangle rectangle1 = new rectangle();
        System.out.println(rectangle1.getBreadth());
        System.out.println(rectangle1.getLength());

        }
    }

