import java.util.Scanner;

public class FactorFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib 
     
        System.out.println("Name is : Ali Shoaib ");
        
        System.out.print("pleas enter number : ");
        int num = input.nextInt();
        for (int i = 1; i <= num; i++) {
            if (num % i == 0)
                System.out.println(i);
        }

    }

}
