public class BinarySearch {

    public static int binarySearch(int[] sortedArr, int target) {
        int low = 0;
        int high = sortedArr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (sortedArr[mid] == target) {
                return mid;
            }

            if (target < sortedArr[mid]) {
                high = mid - 1;
            }

            else {
                low = mid + 1; 
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

        int target = 23;
        int result = binarySearch(numbers, target);

        if (result != -1) {
            System.out.println("Found " + target + " at index: " + result);
        } else {
            System.out.println(target + " not found in the array.");
        }
    }
}