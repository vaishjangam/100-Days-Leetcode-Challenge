class Solution {
    public int singleNumber(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            // getOrDefault: returns current count if num is present, or 0 to avoid NullPointerException
           map.put(num, map.getOrDefault(num, 0) + 1);   

        }

        for(HashMap.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){          //getValue = count
                return entry.getKey();            // getKey = actual array element
            }
        }
        return -1;
    }
}