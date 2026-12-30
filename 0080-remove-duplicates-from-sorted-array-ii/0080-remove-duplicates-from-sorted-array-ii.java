class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if(n <= 2){
            return n;
        }
        int valid = 2;
        for(int i=2;i<n;i++){
            if(nums[i] != nums[valid-2]){
                nums[valid] = nums[i];
                valid++;
            }
        }
        return valid;
    }
}