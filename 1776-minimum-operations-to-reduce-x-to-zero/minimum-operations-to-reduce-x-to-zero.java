class Solution {
    public int minOperations(int[] nums, int x) {
        int sum=0;
        int i=0,j=0;
        int min=Integer.MAX_VALUE;
        for(i=0;i<nums.length;i++){
            sum=sum+nums[i];
            if(sum==x){
                min=i+1;
                break;
            }
            if(sum>x){
                sum=sum-nums[i];
                i--;
                break;
            }
        }
        for(j=nums.length-1;j>i;j--){
            sum=sum+nums[j];
            if(sum==x){
                min=Math.min(min, (nums.length-j+i+1));
            }
            if(sum>x){
                if(i<0) break;
                while(sum>x && i>=0){
                    sum=sum-nums[i];
                    i--;
                }
                if(sum==x){
                    min=Math.min(min, (nums.length-j+i+1));
            }
            }
        }
        if(min!=Integer.MAX_VALUE) return min;
        else return -1;
    }
}