class Solution {
    public boolean containsDuplicate(int[] nums) {
        long n=Arrays.stream(nums)
                    .distinct()
                    .count();
        return n<nums.length;
    }
}