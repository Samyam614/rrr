import java.util.Scanner;

/**
 * Write a description of class calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculator
{
    public static void main(String args[])
    {
        int num1,num2;
        Scanner scan=new Scanner(System.in);
        System.out.println("please enter the numbers");
        num1=scan.nextInt();
        System.out.println("the number is "+num1);
        num2=scan.nextInt();
        System.out.println("the number is "+num2);
    }
}