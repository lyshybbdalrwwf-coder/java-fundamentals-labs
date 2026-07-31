import java.util.Scanner;

public class DayOfWeek{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib
       
        System.out.println("Name is : Ali Shoaib");
        
        
        System.out.print("pleas enter number (1-7) : ");
        int n = input.nextInt();
        switch (n) {
            case 1:
                System.out.println("Saterdey");
                break;

            case 2:
                System.out.println("Sunday");
                break;

            case 3:
                System.out.println("Monday");
                break;

            case 4:
                System.out.println("Tuesday");
                break;

            case 5:
                System.out.println("Wednthday");
                break;

            case 6:
                System.out.println("Thursday");
                break;

            case 7:
                System.out.println("Friday");
                break;

            default:
                System.out.println("please correct number");


        }
    }

}
