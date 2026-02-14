public class BinarySearch {

    public static int binarySearch(int[] sortedArr, int target) {
        int low = 0;
        int high = sortedArr.length - 1;

        while (low <= high) {
            // Integer overflow এড়ানোর জন্য mid এভাবে গণনা করা হয়
            int mid = low + (high - low) / 2;

            // Case 1: যদি mid ইনডেক্সের উপাদানটিই টার্গেট হয়
            if (sortedArr[mid] == target) {
                return mid; // টার্গেট পাওয়া গেছে, ইনডেক্স রিটার্ন করো
            }

            // Case 2: যদি টার্গেট mid উপাদানের চেয়ে ছোট হয়
            if (target < sortedArr[mid]) {
                high = mid - 1; // ডান অর্ধাংশ বাদ দাও
            }
            // Case 3: যদি টার্গেট mid উপাদানের চেয়ে বড় হয়
            else {
                low = mid + 1; // বাম অর্ধাংশ বাদ দাও
            }
        }

        // যদি লুপ শেষ হওয়ার পরেও টার্গেট খুঁজে না পাওয়া যায়
        return -1;
    }

    public static void main(String[] args) {
        // অ্যারেটি অবশ্যই সর্টেড হতে হবে
        int[] numbers = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};

        int target = 23;
        int result = binarySearch(numbers, target);

        if (result != -1) {
            System.out.println("Found " + target + " at index: " + result);
        } else {
            System.out.println(target + " not found in the array.");
        }
        // আউটপুট: Found 23 at index: 5
    }
}