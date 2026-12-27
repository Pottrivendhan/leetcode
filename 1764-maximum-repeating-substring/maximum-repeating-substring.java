class Solution {
    public int maxRepeating(String s, String w) {
        int count = 0;
        String repeated = w;
        while (s.contains(repeated)) {
            count++;
            repeated += w;
        }
        return count;
    }
}
