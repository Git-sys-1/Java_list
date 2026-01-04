package N25class;

public class n49_107_javadoc_method {
    /**
     *
     * @param args These argument supplied to command line
     */
    public static void main(String[]args){
        System.out.println("ggfgb");

        }

    /**
     *
     * @param i first number for add
     * @param j second number to add
     * @return sum of two nUmber as an Integer
     * @throws  Exception if it is 0
     * @deprecated please use another updated method
     */
    public int add(int i , int j)throws  Exception{
        if(i==0){
            throw new Exception();

        }
        int c= i+j;
        System.out.println(i+j);
        return c;
    }
}
