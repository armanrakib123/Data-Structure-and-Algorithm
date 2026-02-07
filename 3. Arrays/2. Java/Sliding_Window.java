public class Sliding_Window {
public int maxSum(int[] arr, int k) {
    int maxW = 0, currentW = 0;
    for (int i = 0; i < k; i++) currentW += arr[i];
    maxW = currentW;
    for (int i = k; i < arr.length; i++) {
        currentW += arr[i] - arr[i - k]; 
        maxW = Math.max(maxW, currentW);
    }
    return maxW;
}
    public static void main(String[] args) {
        Sliding_Window main = new Sliding_Window();
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        System.out.println(main.maxSum(arr, k));
    }
    
}
