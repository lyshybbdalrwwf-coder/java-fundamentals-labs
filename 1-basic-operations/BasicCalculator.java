import java.util.Scanner;

public class BasicCalculator{
      public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            // Ali Shoaib
         
            System.out.println("Name is : Ali Shoaib");
         
            // اله حاسبه
            System.out.print("Please enter the number of calculations : ");
            int n = input.nextInt();
            System.out.println("\n_______________________________________________________________________________________________________________________________\n");
            for (int i = 0; i < n; i++) {
                  System.out.print("Please enter number_1 : ");
                  float num1 = input.nextFloat();
                  System.out.print("please enter operate ( + _ - _ * _ % _ / )? ");
                  char operate = input.next().charAt(0);
                  System.out.print("Please enter number_2 : ");
                  float num2 = input.nextFloat();
                  if (operate=='*') {
                        float r = num1 * num2;
                        System.out.println(num1 + " * " + num2 + " = " + r);
                  } else if (operate=='/') {
                        float r = num1 / num2;
                        System.out.println(num1 + " / " + num2 + " = " + r);
                  } else if (operate=='+') {
                        float r = num1 + num2;
                        System.out.println(num1 + " + " + num2 + " = " + r);
                  } else if (operate=='-') {
                        float r = num1 - num2;
                        System.out.println(num1 + " - " + num2 + " = " + r);
                  } else if (operate=='%') {
                        float r = num1 % num2;
                        System.out.println(num1 + " % " + num2 + " = " + r);
                  } else
                        System.out.println("please enter the correct operation ");
                  
                  System.out.println("*********************************************");
            }
      }
}