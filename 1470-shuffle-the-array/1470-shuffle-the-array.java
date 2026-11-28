class Solution {
    public int[] shuffle(int[] nums, int n) {
       
       //created new ans array for storing shuffled array
        int m = 2*n;
        int ans[] = new int[m];

        //set the pointer;
        int start = 0;
        int end = n;
        int k=0;
        while(start < n && end <= nums.length)
        {
    
        ans[k] = nums[start];
        start++;
        k++;

        ans[k] = nums[end];
        end++;
        k++;

        }

        return ans;
    }
}