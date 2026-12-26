class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if(i != 0 && nums[i] == nums[i - 1]) continue;
            int cur = -1 * nums[i];
            int left = i + 1, right = n - 1;
            while(left < right){
                if(left != i + 1 && nums[left] == nums[left - 1]){
                    left++;
                    continue;
                }
                int sum = nums[left] + nums[right];
                if(sum == cur){ 
                    res.add(List.of(nums[i], nums[left], nums[right]));
                    left++; right--;
                }
                else if(sum < cur) left++;
                else right--;  
            }
        }
        return res;
    }
}
