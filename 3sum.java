import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        int a=0;
        List<List<Integer>> list = new ArrayList<>();
        if(nums.length<3){
            return list;
        }
        Arrays.sort(nums);
        for(int i=0;i<nums.length-2;i++){
            if(i > 0 && nums[i] == nums[i-1]){
    continue;
}
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int target=-(nums[i]);
                if(nums[j]+nums[k]<target){
                    j++;
                }else if(nums[j]+nums[k]>target){
                    k--;
                }else {
    list.add(new ArrayList<>());
    list.get(a).add(nums[i]);
    list.get(a).add(nums[j]);
    list.get(a).add(nums[k]);

    j++;
    k--;

    while(j < k && nums[j] == nums[j-1]){
        j++;
    }

    while(j < k && nums[k] == nums[k+1]){
        k--;
    }

    a++;
}
            }
        }
        return list;
    }
}
