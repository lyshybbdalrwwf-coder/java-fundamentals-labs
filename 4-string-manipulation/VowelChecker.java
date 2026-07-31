import java.util.Scanner;

public class VowelChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib Abdelraouf Ali
    
        System.out.println("Name is : Ali Shoaib");
       
        System.out.print("enter a character : ");
        char c = input.next().toLowerCase().charAt(0);
        switch (c) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println(c + "is Vowel");
                break;
            default:
                if (c >= 'a' && c <= 'z')
                    System.out.println(c + "is consonant");
                else
                    System.out.println("invalid input!");

        }

    }

}
