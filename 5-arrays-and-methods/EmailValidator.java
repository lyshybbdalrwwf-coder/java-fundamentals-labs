import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        // Ali Shoaib 
        
        System.out.println("Name is : Ali Shoaib");
       
        validates();
    }

    public static void validates() {
        Scanner input = new Scanner(System.in);
        System.out.print("please enter your e-mail : ");
        String email = input.nextLine();
        if (email.contains("@") && email.contains(".")) {

            int i = email.indexOf('@');
            int j = email.lastIndexOf('.');

            if (i > 0 && j > i + 1 && j < email.length() - 1) {
                System.out.println("valied e-mail order");
            }
             else {
                System.out.println("invalid e-mail : check the order of characters");
            }
        }
         else {
            System.out.println("invalid e-mail pleas enter  '@' and '.' ");
        }
    }
}
