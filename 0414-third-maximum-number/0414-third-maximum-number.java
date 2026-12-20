class Solution {
    public int thirdMax(int[] nums) {
        int a[]=Arrays.stream(nums)
                .distinct()
                .sorted()
                .toArray();

        return a.length>=3?a[a.length-3]:a[a.length-1];
    }
}