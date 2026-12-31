class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int n = nums.length;
        int maxend = nums[0];
        int minend = nums[0];
        int res1 = nums[0];
        int res2 = nums[0];
        int total_sum = nums[0];
        
        for(int i=1;i<n;i++){
            maxend = Math.max(maxend+nums[i], nums[i]);
            res1 = Math.max(res1,maxend);
            minend = Math.min(minend+nums[i], nums[i]);
            res2 = Math.min(res2,minend);

            total_sum = total_sum + nums[i];
        }

        int maxsum = total_sum - res2;
        if(maxsum==0){
            return res1;
        }
        int final_res = Math.max(res1,maxsum);

        return final_res;
        
        
    }
}