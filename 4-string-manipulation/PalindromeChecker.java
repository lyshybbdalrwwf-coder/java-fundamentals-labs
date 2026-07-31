import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib
      
        System.out.println("Name is : Ali Shoaib");
        
        System.out.print("pleas enter word : ");
        String w = input.nextLine();
        String re = "";
        for (int i = w.length() - 1; i >= 0; i--) {
            re =re + w.charAt(i);
        }
        if (w.equalsIgnoreCase(re))
            System.out.println("is palindrome");
        else
            System.out.println("the word is not palendrome");
    }

}
