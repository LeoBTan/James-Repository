/*
 * Author: James Chee
 * Date: 2026-01-30
 * Problem: CCC '19 J2 - Time to Decompress
 * Description:
 *  This code first scannes the first input for the number of lines.
 *  Then the code enters a while loop that repeates for every line
 *  For each line, it reads an interger which is the number of times the symbol is repeated, and a String containing the symbol itself
 *  The code then enters another while loop which prints the symbol as many times as the number inputed
 *  Then, it prints a new line and decrements the line counter
 *  This process repeats until the number of lines becomes 0
 */

import java.util.Scanner;
public class Decode {
    public static void main(String[]args){
        Scanner scan=new Scanner(System.in);//Initalize the scanner.
            int lineNum=scan.nextInt();//Assign the first givin input to int lineNum
            while (lineNum>0){//So long as there are lines left
                int symbolNum=scan.nextInt();//assign next interger to symbolNum
                String symbol=scan.next();//assign the next string to symbol
                int count=0;//assign int count to zero
                while (count<symbolNum){//so long that symbolNum is greater than count
                    System.out.print(symbol);//print out symbol without adding an extra line
                    count++;//increment the count
                }
                System.out.println("");//This prints nothing and merely adds a line
                lineNum--;//Decrements lineNum by one
            }
    }
}
