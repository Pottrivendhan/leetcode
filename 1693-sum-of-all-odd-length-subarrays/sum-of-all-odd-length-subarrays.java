class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int totalSum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int currentSubarraySum = arr[i];
            totalSum += currentSubarraySum; // Length 1 subarray

            // Jump by 2 to always keep the subarray length odd (3, 5, 7...)
            for (int j = i + 2; j < n; j += 2) {
                currentSubarraySum += arr[j - 1] + arr[j];
                totalSum += currentSubarraySum;
            }
        }
        return totalSum;
    }
}
