class Solution {
    public int thirdMax(int[] nums) {
        int a[]=Arrays.stream(nums)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .mapToInt(Integer::intValue)
                .toArray();
                
        return a.length==3?a[2]:a[0];
    }
}