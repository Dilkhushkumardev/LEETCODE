class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length, left = 0, drop = -1, ans = 1;
        for(int r = 1; r < n; r++){
            if(nums[r - 1] > nums[r]){
                if(drop != -1) left = drop;
                drop = r;
            }
            if(drop != -1){
                boolean leftOk = (drop - 1 == left) || (nums[drop - 2] <= nums[drop]);
                boolean rightOk = (drop == r) || (nums[drop - 1] <= nums[drop + 1]);
                if(!leftOk && !rightOk) left = drop -1;
            }
            ans = Math.max(ans, r - left + 1);
        }
        return ans;
    }
}