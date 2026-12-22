class Solution {
    public int removeElement(int[] nums, int val) {
        int write = 0;
        for (int scan = 0; scan < nums.length; scan++) {
            if (nums[scan] != val) nums[write++] = nums[scan];
        }
        return write;
    }
}
