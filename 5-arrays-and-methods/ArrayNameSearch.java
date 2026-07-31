import java.util.Scanner;

public class ArrayNameSearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib 
        
        System.out.println("Name is : Ali Shoaib ");
        

        String[] names = new String[5];
        System.out.println("pleas enter 5 names");
        for (int i = 0; i < names.length; i++) {
            System.out.print("name " + (i + 1) + " : ");
            names[i] = input.next();
        }
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " ");
        }
        search(names);
    }

    public static void search(String[] s) {
        Scanner input = new Scanner(System.in);
        System.out.print("pleas enter name that you want search it : ");
        String n = input.next();
        boolean isFound = false;
        for (int i = 0; i < s.length; i++) {
            if (n.equalsIgnoreCase(s[i])) {
                System.out.println(n + " found in index : " + i);
                isFound = true;
                break;
            }
        }
        if (isFound == false)
            System.out.println("Name not found");

    }
}
