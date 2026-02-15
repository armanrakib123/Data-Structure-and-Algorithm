public class LinearSearch {
    public static int linearSearch(int[] arr, int target) {
 
        for (int i = 0; i < arr.length; i++) {
           
            if (arr[i] == target) {
                return i; 
            }
        }
     
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 50, 30, 70, 80, 20, 90, 40};
        int target1 = 20;
        int result1 = linearSearch(numbers, target1);
        if (result1 != -1) {
            System.out.println("Found " + target1 + " at index: " + result1);
        } else {
            System.out.println(target1 + " not found in the array.");
        }
        int target2 = 100;
        int result2 = linearSearch(numbers, target2);
        if (result2 != -1) {
            System.out.println("Found " + target2 + " at index: " + result2);
        } else {
            System.out.println(target2 + " not found in the array.");
        }
    }
}