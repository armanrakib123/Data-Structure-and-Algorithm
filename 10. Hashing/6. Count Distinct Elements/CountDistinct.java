import java.util.*;

public class CountDistinct {
    public static void main(String[] args) {
        int[] arr = {4, 2, 1, 3, 2, 4, 1};


        HashSet<Integer> set = new HashSet<>();


        for (int num : arr) {
            set.add(num);
        }

        System.out.println("Distinct elements count: " + set.size());
    }
}
