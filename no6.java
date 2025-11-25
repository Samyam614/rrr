
/**
 * Write a description of class no6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no6
{
    public static void main(String args[])
    {
        int waterlevel=1000;
        System.out.println(" the water level is "+waterlevel);
        String message=(waterlevel>=1000)
        ?"warning!!! the water level is high"
        :"status :normal";
        System.out.println(message);
    }
}