class Solution {
    public int missingNumber(int[] nums) {
        int xor = nums.length;
        for(int i=0; i<nums.length; i++){
            // same numbers xor cancel it and make it 0 
            // while the remaining is the answer
            xor ^= i ^ nums[i];
        }
        return xor;
    }
}