package N25class;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class n53_111_file_handling_ {
    public static void main(String[]args){
/*
        File newFile = new File("n_1_file");
        try {
            newFile.createNewFile();
        } catch (IOException e) {
            System.out.println("Unable to create file");
            throw new RuntimeException(e);
        }*/
        //File writer
        /*
           try {
            FileWriter fileWriter = new FileWriter("n_1_file");
            fileWriter.write("This is a First file of Java");
            fileWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        */
        //Read the File
        /*
        File myFile = new File("kp");

        try {
            Scanner sc = new Scanner(myFile);
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
*/
        //delete the file
        /*
        File  myfile = new File("n_1_file");
        if(myfile.delete()){
            System.out.println("I have deleted"+myfile.getName());
        }else{
            System.out.println("Error This file is Not Deleted");
        }
*/
    }
}
