class Solution {
    public int findNumbers(int[] nums) {
        int n=0;
        int [] counts=new int[nums.length]; 
        for (int i=0;i<nums.length;i++){
            int count=0;
            int curr=nums[i];
            while(curr>0){
                curr=curr/10;
                count++;
            }
            counts[i]=count;
        }
        for(int i:counts){
            if(i%2==0){
                n++;
            }
        }
        return n;
    }
}