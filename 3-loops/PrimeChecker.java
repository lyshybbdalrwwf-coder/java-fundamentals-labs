import java.util.Scanner;

public class PrimeChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib
       
        System.out.println("Name is : Ali Shoaib");
  
        System.out.print("pleas enter number : ");
        int n = input.nextInt();
        if (n <= 1) {
            System.out.println("this number is not prime");
        } else {
            for (int i = 2; i < n ; i++) {
                if (n % i == 0) {
                    System.out.println("this number is not prime");
                    return;
                } 
            }
            System.out.println("this number is prime");
        }
    }

}
