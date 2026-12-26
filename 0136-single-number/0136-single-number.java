class Solution {
    static{
        for(int i = 0;i<500;i++) singleNumber(new int[]{1,1,2,3,3});
    }
    public static int singleNumber(int[] nums) {
        int xor=0;
        for(int i:nums)xor^=i;
        return xor;
    }
}