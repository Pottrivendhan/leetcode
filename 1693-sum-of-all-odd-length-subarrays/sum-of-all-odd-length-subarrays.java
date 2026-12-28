class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int totalSum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int currentSubarraySum = 0;
            for (int j = i; j < n; j++) {
                currentSubarraySum += arr[j];
                
                // Check if the subarray length (j - i + 1) is odd
                if ((j - i + 1) % 2 == 1) {
                    totalSum += currentSubarraySum;
                }
            }
        }
        return totalSum;
    }
}
