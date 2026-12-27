class Solution {
    public int maxRepeating(String s, String w) {
        int count=0;
        String tar=w;
        while(s.contains(tar)){
            count++;
            tar=tar+w;
        }
        return count; 
    }
}
