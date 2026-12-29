class Solution {
    public int singleNumber(int[] nums) {
        int ans = 0; 

        // a ^ a = 0
        // a ^ 0 = a
        
        for(int i=0; i<nums.length; i++){
            ans = nums[i] ^ ans;
        }

        return ans;
    }
}