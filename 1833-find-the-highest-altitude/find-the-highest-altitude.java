class Solution {
    public int largestAltitude(int[] gain) {
        int [] arr=new int [gain.length+1];
        arr[0]=0;
        int pre=0;
        int max=0;
        for(int i=1;i<=gain.length;i++){
            pre=pre+gain[i-1];
            arr[i]=pre;
            max=Math.max(pre,max);
        }
        return max;
    }
}