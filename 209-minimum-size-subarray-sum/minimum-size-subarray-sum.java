class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int low = 0;
        int res = Integer.MAX_VALUE;
        int sum = 0;

        for(int high=0;high<n;high++){
            sum = sum + nums[high];

            while(sum>=target){
                int len = high-low+1;
                if(len<res){
                    res = len;
                }
                low++;
                sum = sum - nums[low-1];
            }
        }

        if(res == Integer.MAX_VALUE){
            return 0;
        }

        return res;
    }
}