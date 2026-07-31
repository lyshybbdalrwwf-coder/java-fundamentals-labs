import java.util.Scanner;

public class SentenceOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib 
        
        System.out.println("Name is : Ali Shoaib ");
       
        System.out.print("pleas enter your string : ");
        String s = input.nextLine();
        //to lower case
        System.out.println(s);
        System.out.println("lowercase : (" + s.toLowerCase() + " )");
        
        System.out.println("replace is " + s.replace('S', '*'));
        System.out.print("pleas enter word : ");
        String d = input.nextLine();
        boolean a = s.startsWith(d);
        System.out.println("starts with" + d + " ? " + a);

    }

}
