import java.io.*;
import java.util.*;

public class Solution {
    
    static boolean flag = true;
    static int b;
    static int h;
    
    static{
        Scanner sobj = new Scanner(System.in);
        b = sobj.nextInt();
        h = sobj.nextInt();
        
        if(b <= 0 || h <= 0){
            flag = false;
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }
    }

    public static void main(String[] args) {
        
        if (flag) {
            int area = b * h;
            System.out.println(area);
        }
    }
}
