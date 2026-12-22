class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int unique = 0;
        for (int scan = 1; scan < nums.length; scan++) {
            if (nums[scan] != nums[unique]) {
                unique++;
                nums[unique] = nums[scan];
            }
        }
        return unique + 1;
    }
}
