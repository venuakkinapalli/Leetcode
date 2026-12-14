class Solution {
    public int smallestRepunitDivByK(int k) {
        int p=1;
        int r=0;
        for(int i=1;i<=k;i++){
            r=(r*10+1)%k;
            if(r==0) return i;
        }
        return -1;
    }
}