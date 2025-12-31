package pack_files;

import java.io.BufferedReader;
import java.io.FileReader;

public class ReadingFile {
    public static void main(String[]args){

    try{
        FileReader fr=new FileReader("C:\\f\\data.txt");
        BufferedReader br=new BufferedReader(fr);
      /*  String s= br.readLine();
        System.out.println(s);
        fr.close();
        br.close();*/ //read only one line

        String s;
        while ((s= br.readLine())!=null){
            System.out.println(s);
        }

    } catch (Exception e) {

    }

    }
}
