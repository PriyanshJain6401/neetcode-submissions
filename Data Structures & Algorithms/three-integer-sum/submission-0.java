class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0)
                break; // sorted, so no later triplet can sum to 0
            if (i > 0 && nums[i] == nums[i - 1])
                continue; // skip duplicate first elements
            int target = 0 - nums[i];
            int l = i + 1;
            int r = nums.length - 1;
            ArrayList<Integer> temp = new ArrayList<>();
            while (l < r) {
                if (nums[l] + nums[r] > target) {
                    r--;
                } else if (nums[l] + nums[r] < target) {
                    l++;
                } else {
                    temp.add(nums[i]);
                    temp.add(nums[l]);
                    temp.add(nums[r]);
                    list.add(temp);
                    while (l < r && nums[l] == nums[l + 1]) l++;
                    while (l < r && nums[r] == nums[r - 1]) r--;
                    l++;
                    r--;
                    temp = new ArrayList<>();
                }
            }
        }
        return list;
    }
}
