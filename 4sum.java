class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> list = new ArrayList<>();

        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            for (int j = i + 1; j < nums.length - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                int right = j + 1;
                int left = nums.length - 1;
                while (right < left) {
                    long sum = (long) nums[i] + nums[j] + nums[right] + nums[left];
                    if (sum == target) {
                        List<Integer> temp = new ArrayList<>();

                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[right]);
                        temp.add(nums[left]);

                        list.add(temp);

                        left--;
                        right++;

                        while (right < left && nums[right] == nums[right - 1]) {
                            right++;
                        }

                        while (right < left && nums[left] == nums[left + 1]) {
                            left--;
                        }
                    } else if (sum < target) {
                        right++;
                    } else {
                        left--;
                    }
                }
            }

        }
        return list;
    }
}
