class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int z=nums.length/2;
        int x=0;
        int y=nums.length-1;
        while(x<z){
            if(nums[x]==nums[z] ||nums[y]==nums[z] ){
                return false;
            }else{
                x++;
                y--;
            }
        }
        return true;
    }
}
