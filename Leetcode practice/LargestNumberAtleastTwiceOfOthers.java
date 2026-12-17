class Solution {
    public int dominantIndex(int[] nums) {
        int greatest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > nums[greatest]) {
                greatest = i;
            }
        }
        for (int j = 0; j < nums.length; j++) {
            if (j != greatest && nums[greatest] < 2 * nums[j]) {
                return -1;
            }
        }
        return greatest;
    }
}
