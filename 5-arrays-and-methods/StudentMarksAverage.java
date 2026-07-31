import java.util.Scanner;

public class StudentMarksAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib 
    
        System.out.println("Name is : Ali Shoaib ");
      

        double[] m = new double[10];
        System.out.println("pleas enter 10 Student marks");
        for (int i = 0; i < m.length; i++) {
            System.out.print("enter mark " + (i + 1) + " : ");
            m[i] = input.nextDouble();
        }
        average(m);
    }

    public static void average(double[] b) {
        double total = 0;
        for (int i = 0; i < b.length; i++) {
            total += b[i];
        }
        double avr = total / 10.0;
        System.out.println("the average is : " + avr);
    }

}
