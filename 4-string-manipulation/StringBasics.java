import java.util.Scanner;

public class StringBasics {
    public static void main(String[] args) {
        Scanner input=new Scanner (System.in);
        // Ali Shoaib 
        
        System.out.println("Name is : Ali Shoaib ");
       
        System.out.print("enter your String : ");
        String s=input.nextLine();
        System.out.println(s);
        System.out.println("the length of "+s+" is "+s.length());
        System.out.println("the uppercase from "+s+" is "+s.toUpperCase());
        System.out.println("the first charactor in "+s+" is "+s.charAt(0));
    }
}
