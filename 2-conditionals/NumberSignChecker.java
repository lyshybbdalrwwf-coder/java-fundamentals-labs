import java.util.Scanner;
public class NumberSignChecker{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
//Ali Shoaib

System.out.println("Ali Shoaib ");

System.out.print("pleas enter the value : ");
int v=input.nextInt();
if(v>0){
System.out.println("this value is positive");}
else if(v<0){
System.out.println("this value is negative");}
else{
System.out.println("this value = 0");}

}
}
