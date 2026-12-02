import java.util.Scanner;

public class circle {
    public static void main(String[] args)
    {
    Scanner input = new Scanner(System.in);
    
    double k = 110; 
    double h = 110;
    System.out.print("radius: ");
    double r = input.nextDouble();
    System.out.print("height: ");
    double height = input.nextDouble();
    int count = 0;
    int hcount = 0;
    double step = 0.1;//in millimeters
    double hstep = 0.2;
    double speed = 10; 
    double x = Math.round((k-r) * 100.0) / 100.0;
    double y = Math.round((h+r) * 100.0) / 100.0;
    
    System.out.println("G90");
    System.out.println("G1 X" + (k-r) + " Y" + (h+r) + " F" + speed+ ";");
    
    while(hcount < (height/hstep))
    {
        System.out.println("G90");
        System.out.println("G1 X" + (k-r) + " Y" + (h+r) + " F" + speed+ ";");
        while(count<((2*r)/step))
        {
        x += step;
        x = Math.round((x) * 100.0) / 100.0;
        y = -1 * (-Math.sqrt((r*r)-((x-k)*(x-k)))-h);
        y = Math.round((y) * 100.0) / 100.0;
        System.out.println("G1 X" + x + " Y" + y + " F" + speed + ";");
        count++;
        }  
    
        count = 0;
        System.out.println("G1 Y" + (h+r) + " F" + speed+ ";");
        System.out.println("G1 X" + (k-r) + " F" + speed+ ";");
        x = Math.round((k-r) * 100.0) / 100.0;
        y = Math.round((h+r) * 100.0) / 100.0;
    
        while(count<((2*r)/step))
        {
        x += step;
        x = Math.round((x) * 100.0) / 100.0;
        y = -1 * (Math.sqrt((r*r)-((x-k)*(x-k)))-h);
        y = Math.round((y) * 100.0) / 100.0;
        System.out.println("G1 X" + x + " Y" + y + " F" + speed + ";");
        count++;
        }
        x = Math.round((k-r) * 100.0) / 100.0;
        y = Math.round((h+r) * 100.0) / 100.0;
        System.out.println("G91");
        System.out.println("G1 Z-1 F1");
        hcount++;
    }    
    }
}
