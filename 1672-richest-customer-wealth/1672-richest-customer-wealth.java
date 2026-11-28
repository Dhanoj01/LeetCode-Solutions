class Solution {
    public int maximumWealth(int[][] accounts) {
        
      int ans =0;

      for(int num = 0 ; num < accounts.length ; num++)
      {
        int sum = 0;

        for(int  n : accounts[num])
        {
            sum = sum+n;
        }

        ans = Math.max(ans, sum);
      }

      return ans;
    }
}