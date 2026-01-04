package Experiment_and_practice_Set;
class InvalidInputException extends Exception {
    public String toString() {
        return "return 8 and 9";
    }

    public String getMessage() {
        return "wrong";
    }
}


    class canNotDevideby0 extends Exception {
        public String toString() {
            return "can not devide by zero";
        }

        public String getMessage() {
            return "wrong";
        }

    } class MaximumPriority extends Exception {

        public String toString() {
            return "not bigger than 10000";
        }

        public String getMessage() {
            return "wrong";
        }

    }class MulMaximumPriority extends Exception {
        public String toString() {
            return "not bigger than 7000";
        }

        public String getMessage() {
            return "wrong";
        }

    }


    class calculatore {
        double add(double a, double b) throws InvalidInputException {
            if (a==8 || b==9) {
                throw new InvalidInputException();
            }
            return a + b;
        }

        double minus(double a, double b) {
            return a - b;
        }

        double multiply(double a, double b)throws MulMaximumPriority {
            if(a>=7000 || b>=7000){
                throw new MulMaximumPriority();
            }
            return a * b;
        }

        double division(double a, double b) throws canNotDevideby0,MaximumPriority{
            if(a==0){
                throw new canNotDevideby0();
            }else if(a>=1000000 || b>=1000000){
                throw  new MaximumPriority();
            }
            return a / b;
        }
}
    interface c{
     void f(int c);
    }
    class  o implements c{
    public void f(int c){

    }
    }


    public class n_36_103_calculater{
        public static void main(String[] args) throws MulMaximumPriority, MaximumPriority, canNotDevideby0,InvalidInputException {
            calculatore c = new calculatore();
            c.multiply(10, 39000);
         /*   System.out.println(c.division(10, 3900));
            System.out.println(c.multiply(10, 3900));

            System.out.println(c.add(23,4));*/

        }
    }

