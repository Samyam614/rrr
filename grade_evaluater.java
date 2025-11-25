import java.util.Scanner;

/**
 * Write a description of class grade_evaluater here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class grade_evaluater
{
  public static void main(String[] args)
  {
      int n;
      Scanner scan=new Scanner(System.in);
      System.out.println("please enter your grade");
      n=scan.nextInt();
      if(n>=40 && n<100)
      {
          System.out.println("pass");
      }
      else if(n>100)
      {
          System.out.println("invalid");
      }
      else
      {
      System.out.println("fail");
    }
    }
}
