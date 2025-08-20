
package pitogo.elizabeth;

import java.util.Scanner;


public class PitogoElizabeth {

    
    public static void main(String[] args) {
        
       Scanner sc = new Scanner(System.in);
       
        System.out.print("Enter price per kilogram of rice: ");
        double price = sc.nextDouble();
        
        System.out.print("Enter weight purchased (KG): ");
        double weight = sc.nextDouble();
        
        
        double total =  price * weight;
        
        System.out.println("Total cost: "+total);
       
    }
    
}
