package loops;
import java.util.Scanner;

public class factorial {
    
    public void facts(){
    
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an number: ");
        int num = scanner.nextInt();
        
        long factor = 1;
        
        for(int i = 1; i <= num; i++){
        
            factor *= i;
        }
        System.out.println("Factorial of number is: " + factor);
        
        scanner.close();
    }
}
