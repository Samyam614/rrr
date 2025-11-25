import java.util.Scanner;

/**
 * Write a description of class no7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no7
{
   public static void main(String args[])
   {
       String name;
       String medicinename;
       int price;
       int dose;
       int stock;
       Scanner scan = new Scanner(System.in);
       System.out.println("enter the name");
       name=scan.nextLine();
       System.out.println("enter the medicine name");
       medicinename=scan.nextLine();
       System.out.println("enter the price");
       price=scan.nextInt();
       System.out.println("enter the dose");
       dose=scan.nextInt();
       System.out.println("enter the stock");
       stock=scan.nextInt();
       if(dose>500){
       System.out.println("sorry the medicine cannot be prescribed");
    }
    else{
        System.out.println("the prescription is ready");
    }
       
   }
   
}