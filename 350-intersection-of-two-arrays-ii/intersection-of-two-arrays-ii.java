class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        int i=0;
        int j=0;

        int[] res = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;

        Arrays.sort(nums1);
        Arrays.sort(nums2);
        while( i<m && j<n ){
            if(nums1[i] == nums2[j]){
                res[k] = nums1[i];
                i++;
                j++;
                k++;
            }else if(nums1[i] < nums2[j]){
                i++;
            }else{
                j++;
            }

        }

        return java.util.Arrays.copyOf(res, k);

    }
}