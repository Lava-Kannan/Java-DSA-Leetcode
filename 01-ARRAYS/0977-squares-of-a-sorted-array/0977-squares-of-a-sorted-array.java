class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0, right = nums.length - 1, write = nums.length - 1;
        while (left <= right) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                result[write--] = nums[left] * nums[left++];
            } else {
                result[write--] = nums[right] * nums[right--];
            }
        }
        return result;
    }
}
