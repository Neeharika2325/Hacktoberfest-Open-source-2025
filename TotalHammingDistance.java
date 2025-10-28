class Solution {
    public int totalHammingDistance(int[] nums) {
        int sum=0,len=nums.length;
        for(int i=0;i<32;i++){
            int ones=0;
            for(int j=0;j<len;j++){
            if((nums[j]&(1<<i))!=0)
            ones++;
        }
        int zeroes=len-ones;
        sum=sum+(ones*zeroes);
    }
    return sum;
    }
}
