class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        for(int i = m, j = 0; i < m+n; i++){
            nums1[i] = nums2[j++];
        }

            for(int j = 0; j < m+n-1; j++){
                for(int i = 0; i < m+n-1; i++){
                    int temp = 0;

                if(nums1[i] > nums1[i+1]){
                    temp = nums1[i];
                    nums1[i] = nums1[i+1];
                    nums1[i+1] = temp;
                }
            }
        }
    }
}