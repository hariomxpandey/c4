public class LargestinArray {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 2, 8};
        int largest = findLargest(arr);
        System.out.println("The largest element in the array is: " + largest);
    }

    public static int findLargest(int[] arr) {
        int largest = arr[0]; // Assume the first element is the largest
        for (int num : arr) {
            if (num > largest) {
                largest = num; // Update largest if current number is greater
            }
        }
        return largest;
    }
    
}
