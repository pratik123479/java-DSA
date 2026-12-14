class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int j=m-1;
        int k=n-1;
        int l=nums1.length-1;
        
        while(j>=0 && k>=0){
            if(nums1[j]>nums2[k]){
                nums1[l]=nums1[j];
                j--;
                l--;
            }else{
                nums1[l]=nums2[k];
                k--;
                l--;
            }
        }
        while(j>=0){
             nums1[l]=nums1[j];
                j--;
                l--;
        }
        while(k>=0){
              nums1[l]=nums2[k];
                k--;
                l--;
        }
    }
}
