// CountPositiveNegativeZero in Array
import java.util.Scanner;
public class CountPosNegZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int countPositive = 0;
        int countNegative = 0;
        int countZero = 0;
        for (int num : arr) {
            if (num > 0) {
                countPositive++;
            } else if (num < 0) {
                countNegative++;
            } else {
                countZero++;
            }
        }
        System.out.println("Number of positive numbers: " + countPositive);
        System.out.println("Number of negative numbers: " + countNegative);
        System.out.println("Number of zeros: " + countZero);
        sc.close();
    }
    
}