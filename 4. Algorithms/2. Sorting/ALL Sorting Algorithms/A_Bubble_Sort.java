import java.util.Arrays;

public class A_Bubble_Sort {
    
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
          
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    
                    swapped = true;
                }
            }
            
            if (!swapped) break;
        }
    }

    public static void main(String[] args) {
        int[] data = {64, 34, 25, 12, 22, 11, 90};
        
        System.out.println("সর্টিংয়ের আগে: " + Arrays.toString(data));
        
        bubbleSort(data);
        
        System.out.println("সর্টিংয়ের পরে: " + Arrays.toString(data));
    }
}

// Time Complexity (Worst/Avg) O(n^2) — যখন ডেটা উল্টোভাবে সাজানো থাকে।
// Time Complexity (Best Case) O(n) — যখন ডেটা আগে থেকেই সাজানো থাকে (অপ্টিমাইজড কোডে)।
// Space Complexity            O(1) — কারণ এটি কোনো বাড়তি মেমরি নেয় না (In-place)।
// StabilityStable — সমান মান সম্পন্ন এলিমেন্টগুলোর আদি অবস্থান ঠিক থাকে।


// ১. কীভাবে কাজ করে? (Step-by-step Logic)
// ধরা যাক একটি অ্যারে: [5, 1, 4, 2]

// প্রথম পাস (First Pass):

// 5 > 1? হ্যাঁ, Swap: [1, 5, 4, 2]

// 5 > 4? হ্যাঁ, Swap: [1, 4, 5, 2]

// 5 > 2? হ্যাঁ, Swap: [1, 4, 2, 5] (সবচেয়ে বড় '5' এখন শেষে)।

// দ্বিতীয় পাস (Second Pass):

// 1 > 4? না।

// 4 > 2? হ্যাঁ, Swap: [1, 2, 4, 5]

// তৃতীয় পাস (Third Pass):

// সবগুলো সঠিক ক্রমে আছে, তাই কোনো পরিবর্তন হবে না।




// এখানে temp ব্যবহার করা হয় দুইটা ভ্যালু swap (অদলবদল) করার জন্য।
// Step by step দেখো:

// 1️⃣ arr[0] = arr[1];
// → এখন array হয়ে গেল {3, 3}
// (কারণ 5 হারিয়ে গেছে)

// 2️⃣ arr[1] = arr[0];
// → {3, 3}

// int temp = arr[0];   // temp = 5
// arr[0] = arr[1];     // arr[0] = 3
// arr[1] = temp;       // arr[1] = 5


// swapped ব্যবহার করা হয়েছে:

// ✔ unnecessary loop বন্ধ করার জন্য
// ✔ algorithm optimize করার জন্য
// ✔ best case time complexity কমানোর জন্য

// swapped = false;
// প্রতি pass শুরুর সময় ধরে নেওয়া হয় —
// এই pass এ কোনো swap হয়নি।

// swapped = true;
// মানে array এখনও পুরো sorted না।

// if (!swapped) break;
// মানে:

// 👉 যদি কোনো swap না হয়
// 👉 তাহলে array already sorted
// 👉 তাই loop বন্ধ করে দাও