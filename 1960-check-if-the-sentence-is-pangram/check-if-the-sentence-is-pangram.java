class Solution {
    public boolean checkIfPangram(String s) {
        if (s.length() < 26) {
            return false;
        }
        
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        
        return map.size() == 26;
    }
}
