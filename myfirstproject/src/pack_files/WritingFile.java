package pack_files;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WritingFile
{
    public static void main(String[]args){
        try{
            Scanner sc=new Scanner(System.in);
            System.out.println(" enter any date");
            String s= sc.nextLine();
            FileWriter fw=new FileWriter("C:\\f\\data1.txt");
            BufferedWriter bw=new BufferedWriter(fw);
            bw.write(s);
            bw.close();
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
