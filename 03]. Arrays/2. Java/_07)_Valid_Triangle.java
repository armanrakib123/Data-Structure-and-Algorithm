import java.util.Arrays;
class Solution {
    public int triangleNumber(int[] nums) {
       Arrays.sort(nums);
        int c=0;
        
       for(int i=nums.length-1;i>=0;i--){ 
           int l=0,r=i-1;
            while(l<r){
           if(nums[l]+nums[r]>nums[i]){
               c=c+(r-l);
               r--;
           }
           else{
               l++;
           }
       }
       }
        return c;
    }
}
public class Main {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.triangleNumber(new int[]{2,2,3,4}));
    }
}