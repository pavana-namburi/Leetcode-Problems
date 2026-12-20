class Solution {
    public int[] sortedSquares(int[] nums) {
        return Arrays.stream(nums)
                    .map(e -> e*e)
                    .sorted()
                    .toArray();
    }
}
