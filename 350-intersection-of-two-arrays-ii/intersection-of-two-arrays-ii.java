class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        boolean[] visited = new boolean[n];
        int[] ans = new int[Math.min(m, n)];
        int k = 0;

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(nums1[i] == nums2[j] && !visited[j]){
                    ans[k] = nums1[i];
                    k++;
                    visited[j] = true;
                    break;
                } 
            }
        }

        return java.util.Arrays.copyOf(ans, k);
    }
}