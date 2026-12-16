class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int h[] = new int[n+1];

        for(int i=0; i<n; i++){
            if(nums[i]>0 && nums[i]<=n){
                h[nums[i]]=1;
            }
        }

        for(int i=1; i<=n; i++){
            if(h[i]==0){
                return i;
            }
        }

        return 0;
    }
}