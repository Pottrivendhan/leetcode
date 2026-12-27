/*class Solution {
    public int minStartValue(int[] nums) {
        for (int j = 1; j <= 10001; j++) {
            int[] arr = new int[nums.length + 1];
            arr[0] = j;
            int pre = j; // Start running total with j

            // Use <= so the last element of nums is included
            for (int i = 1; i <= nums.length; i++) {
                pre += nums[i - 1];
                arr[i] = pre;
            }

            // Check if ALL elements in arr are >= 1
            boolean allValid = true;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] < 1) {
                    allValid = false;
                    break;
                }
            }

            if (allValid) {
                return j; // Only return j if every sum stayed >= 1
            }
        }
        return -1;
    }
}*/
class Solution {
    public int minStartValue(int[] nums) {
        int pre = 0;
        int minPre = 0;

        for (int num : nums) {
            pre += num;
            minPre = Math.min(minPre, pre);
        }

        return 1 - minPre;
    }
}

