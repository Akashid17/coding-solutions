import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);
        
        int lineNum = 1;
        
        while(sobj.hasNextLine()){
            String line = sobj.nextLine();
            System.out.println(lineNum+" "+line);
            
            lineNum += 1;
        }
        sobj.close();
    }
}
