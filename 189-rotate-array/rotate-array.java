class Solution {
    public void rotate(int[] nums, int k) {
        int len = nums.length;
        k = k % len;
        int[] temp = new int[k];
        
        // Fix 1: Loop 0 to k-1
        for (int i = 0; i < k; i++) {
            temp[i] = nums[len - k + i];
        }
        
        // Fix 2: Loop backwards from len-k-1 down to 0
        for (int i = len - k - 1; i >= 0; i--) {
            nums[i + k] = nums[i];
        }
        
        // Loop 3: Already perfect!
        for (int i = 0; i < k; i++) {
            nums[i] = temp[i];
        }
    }
}
