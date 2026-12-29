class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // getOrDefault: returns current count if num is present, or 0 to avoid NullPointerException
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }

        for(int i=0; i<nums.length; i++){
            if(map.get(nums[i]) == 1){
                return nums[i];
            }
        }
        return -1;
    }
}