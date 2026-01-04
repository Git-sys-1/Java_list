package delljavaa;

public class w3 {
    public static void main(String[] args) {
                int result = sum(0, 10);
                System.out.println(result);
            }
            public static int sum(int start, int end) {
                if (end > start) {
                    System.out.println(end +" "+start);
                //    System.out.print(start);
                    return end + sum(start, end - 1);
                } else {
                    return end;
                }
            }
        }
