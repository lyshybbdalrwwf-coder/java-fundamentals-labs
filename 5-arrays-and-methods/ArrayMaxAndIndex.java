import java.util.Scanner;

public class ArrayMaxAndIndex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Ali Shoaib 

        System.out.println("Name is : Ali Shoaib ");
      

        int[] arr = new int[5];
        System.out.println("pleas enter 5 values : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }

        maxvalue(arr);

    }

    public static void maxvalue(int[] n) {
        int max = n[0];
        int index = 0;
        for (int i = 0; i < n.length; i++) {
            if (n[i] > max) {
                max = n[i];
                index = i;
            }

        }
        System.out.println("max value is : " + max);
        System.out.println("index is : " + index);
    }
}
