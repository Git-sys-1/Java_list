package delljavaa;
class Nil{
    int Name;
    int Age;
    public void setAge(int Agee){
        Age =Agee;
    }
    public int getAge(){
        return Age;
    }
        }

public class class_get_set {
    public static void main(String[]args){
        Nil Nii = new Nil();
        Nii.setAge(23);
        System.out.println(Nii.getAge());

    }
}
