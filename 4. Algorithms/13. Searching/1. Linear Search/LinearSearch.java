public class LinearSearch {

    /**
     * This function performs a linear search on an array.
     * @param arr The array to search in.
     * @param target The value to search for.
     * @return The index of the target if found, otherwise -1.
     */
    public static int linearSearch(int[] arr, int target) {
        // অ্যারের শুরু থেকে শেষ পর্যন্ত প্রতিটি উপাদান পরীক্ষা করার জন্য লুপ
        for (int i = 0; i < arr.length; i++) {
            // যদি বর্তমান উপাদানটি টার্গেটের সমান হয়
            if (arr[i] == target) {
                return i; // ইনডেক্সটি রিটার্ন করো
            }
        }
        // যদি পুরো অ্যারে খোঁজার পরেও টার্গেট না পাওয়া যায়
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 50, 30, 70, 80, 20, 90, 40};

        // Case 1: টার্গেট খুঁজে পাওয়া যাবে
        int target1 = 20;
        int result1 = linearSearch(numbers, target1);
        if (result1 != -1) {
            System.out.println("Found " + target1 + " at index: " + result1);
        } else {
            System.out.println(target1 + " not found in the array.");
        }
        // আউটপুট: Found 20 at index: 5

        // Case 2: টার্গেট খুঁজে পাওয়া যাবে না
        int target2 = 100;
        int result2 = linearSearch(numbers, target2);
        if (result2 != -1) {
            System.out.println("Found " + target2 + " at index: " + result2);
        } else {
            System.out.println(target2 + " not found in the array.");
        }
        // আউটপুট: 100 not found in the array.
    }
}