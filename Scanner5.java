package Lessons.ScannerClass;

import java.util.*;
//or import.util.Scanner;

public class Scanner5
{
    public static void main(String[]args)
    {
        Scanner keysIn=new Scanner(System.in);
        System.out.println("please enter two string values");
        String i1 = keysIn.nextLine();
        String i2 = keysIn.nextLine();
        System.out.println("i1= " + i1);
        System.out.println("i2= " + i2);
        System.out.println("i1 + i2 = "+(i1+i2));


    }
}
