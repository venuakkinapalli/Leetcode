class Solution {
    public void nextPermutation(int[] nums) {
        int index=-1,temp=0;
         for(int i=nums.length-1;i>0;i--){
            if(nums[i]>nums[i-1]){
                index=i-1;
                break;
            }
        }
        if(index==-1){
            int l=index+1;
            int r=nums.length-1;
            while(l<r){
                int p=nums[r];
                nums[r]=nums[l];
                nums[l]=p;
                r--;
                l++;
            }
            return;
        }
        for(int i=nums.length-1;i>0 && i>index ;i--){
            if(nums[i]>nums[index]){
                temp=i;
                break;
            }
        }
        int t=nums[temp];
        nums[temp]=nums[index];
        nums[index]=t;
        int l=index+1;
        int r=nums.length-1;
        while(l<r){
            int p=nums[r];
            nums[r]=nums[l];
            nums[l]=p;
            r--;
            l++;
        }
    }
}
