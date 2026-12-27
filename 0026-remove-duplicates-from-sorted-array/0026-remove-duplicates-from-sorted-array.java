class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> s=new LinkedHashSet<>();int count=0;
        for(int i=0;i<nums.length;i++){
            if(!s.contains(nums[i])){
                s.add(nums[i]);
                
            }
        }
        for(int i:s){
            nums[count++]=i;
        }
        return count;

    }
}