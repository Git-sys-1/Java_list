package javagroup;
class My{
    private  int id ;
    private String name ;
   public My(){
       id = 34;
       name = "Please Enter Your Name";
   }
   public My(String Name ,int Id){
        id=Id;
        name = Name;
       System.out.println(Id+"\n"+ Name);

    }


    public String getName(){
        return name;
    }
    public void setName(String n){
        this.name =n;
    }
    public void  setId(int i){
        this.id = i;
    }
    public int getId(){
        return id;
    }
}
public class n19_Consuctruction_injava_42 {

    public static void main (String []args) {
        My Nikhil = new My();
        My avbb = new My("$",54);
//         Nikhil.setName("Nikhil");
        //  Nikhil.setId(234);
//        System.out.println(Nikhil.getName());
//         System.out.println(Nikhil.getId());
        /// System.out.println(Nikhil.getName());

    }


}
