import java.util.Scanner;

public class MultiplicationTable{
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        // Ali Shoaib
  
        System.out.println("Name is : Ali Shoaib");
    
System.out.print("enter number pleas : ");
int n=input.nextInt();
int i=1;
while(i<=12){
System.out.println(n+"*"+i+"="+ (n*i));
 i++;}
    }
}
