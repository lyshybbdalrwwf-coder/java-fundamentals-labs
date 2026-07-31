import java.util.Scanner;

public class GradeCalculator{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib
       
        System.out.println("Name is : Ali Shoaib");
     
        System.out.print("pleas enter mark : ");
        double mark = input.nextDouble();

        if (mark >= 85)
            System.out.println("grade is : A");
        else if (mark >= 70)
            System.out.println("grade is : B");
        else if (mark >= 60)
            System.out.println("grade is : C");
        else if (mark >= 50)
            System.out.println("grade is : D");
        else
            System.out.println("grade is : F");

    }
}
