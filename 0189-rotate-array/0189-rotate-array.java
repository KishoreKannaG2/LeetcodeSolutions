class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        if (k == 0) return;

        int[] tail = java.util.Arrays.copyOfRange(nums, n - k, n);
        System.arraycopy(nums, 0, nums, k, n - k);
        System.arraycopy(tail, 0, nums, 0, k);
    }
}
