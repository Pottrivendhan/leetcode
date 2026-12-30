class Solution {
    public boolean isAnagram(String ana){
        char[] ans =ana.toCharArray();
        int i=0;
        int j=ans.length-1;
        while(i<j){
            if(ans[i]!=ans[j]){
                return false;
            }
            i++;
            j--;
        }return true;
    }
    public String firstPalindrome(String[] words) {
        for(int i=0;i<words.length;i++){
            if(isAnagram(words[i])){
                return words[i];
            }
        }
        return "";
        
    }
}