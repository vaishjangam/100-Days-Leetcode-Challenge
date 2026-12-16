class Solution {
    public int[] twoSum(int[] nums, int target) {
        int required = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            required = target - nums[i];

            // if required value is already in the map then return that required value's index and current index
            if(map.containsKey(required)){
               return new int[]{map.get(required), i}; //returns 
            }

            // if required value is not in map put it in map
             map.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }
}