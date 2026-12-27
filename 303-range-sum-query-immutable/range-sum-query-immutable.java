class NumArray {
    int [] arr;
    public NumArray(int[] nums) {
        int prefixsum=0;
        arr=new int[nums.length+1];
        arr[0]=0;
        for(int i=1;i<=nums.length;i++){
            prefixsum+=nums[i-1];
            arr[i]=prefixsum;
        }
    }
    public int sumRange(int left, int right) {
        return (arr[right+1]-arr[left]);        
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */