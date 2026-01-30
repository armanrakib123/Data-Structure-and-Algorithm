//Greedy Algorithm বা লোভী অ্যালগরিদম হলো এমন একটি পদ্ধতি যেখানে কোনো সমস্যার সমাধানের প্রতিটি ধাপে সেই মুহূর্তের জন্য যা সবচেয়ে সেরা বা লাভজনক মনে হয়,
//সেটিকেই বেছে নেওয়া হয়। এর মূল লক্ষ্য হলো ধাপে ধাপে "Local Optimal" (তাত্ক্ষণিক সেরা) সিদ্ধান্ত নিয়ে চূড়ান্ত পর্যায়ে একটি "Global Optimal" (সামগ্রিক সেরা) সমাধানে পৌঁছানো।
//1. Greedy Choice Property: প্রতিটি ধাপে বর্তমানের জন্য সেরা বিকল্পটি বেছে নেওয়া।
//২. Optimal Substructure: যদি ছোট ছোট অংশের সেরা সমাধানগুলো মিলে মূল সমস্যার সেরা সমাধান দেয়।
//৩. No Backtracking: একবার সিদ্ধান্ত নিয়ে ফেললে সেটি আর পরিবর্তন বা পেছনে ফিরে যাওয়া যায় না।

import java.util.*;

class Activity {
    int start, finish;
    Activity(int start, int finish) {
        this.start = start;
        this.finish = finish;
    }
}

public class Greedy{
    public static void selectActivities(List<Activity> list) {
        // ১. ফিনিশ টাইম অনুযায়ী সর্ট করা (Greedy Choice)
        Collections.sort(list, (a, b) -> a.finish - b.finish);

        System.out.println("Selected Activities:");

        // প্রথম কাজ সবসময় সিলেক্ট করা হবে
        Activity lastSelected = list.get(0);
        System.out.println("Activity: (" + lastSelected.start + ", " + lastSelected.finish + ")");

        for (int i = 1; i < list.size(); i++) {
            // যদি বর্তমান কাজের শুরু আগের কাজের শেষ সময়ের পর হয়
            if (list.get(i).start >= lastSelected.finish) {
                lastSelected = list.get(i);
                System.out.println("Activity: (" + lastSelected.start + ", " + lastSelected.finish + ")");
            }
        }
    }

    public static void main(String[] args) {
        List<Activity> activities = new ArrayList<>();
        activities.add(new Activity(1, 4));
        activities.add(new Activity(3, 5));
        activities.add(new Activity(0, 6));
        activities.add(new Activity(5, 7));
        activities.add(new Activity(8, 9));

        selectActivities(activities);
    }
}