public class SearchExample {
    public static void main(String[] args) {
        int[] arr = {15, 25, 35, 45, 55};
        int x = 35;
        int foundIndex = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println("Element found at index: " + foundIndex);
        } else {
            System.out.println("Element not found.");
        }
    }
}
