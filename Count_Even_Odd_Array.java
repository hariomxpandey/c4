public class Count_Even_Odd_Array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int countEven = 0;
        int countOdd = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                countEven++;
            } else {
                countOdd++;
            }
        }
        System.out.println("Number of even numbers: " + countEven);
        System.out.println("Number of odd numbers: " + countOdd);
    }

    
}
