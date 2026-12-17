class Solution {
    public void sortColors(int[] nums) {
        int n = nums.length;
        for(int i=0;i<n-1;i++){
            int j = 0;
            int k = j+1;
            while(k<n){
                if(nums[j]<=nums[k]){
                    j++;
                    k++;
                }
                else{
                    int temp = nums[j];
                    nums[j]=nums[k];
                    nums[k] = temp;
                    j++;
                    k++;
                }
            }
        }
        
    }
}