class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> a= Arrays.stream(nums1)
                        .boxed()
                        .collect(Collectors.toSet());
        
        return Arrays.stream(nums2)
                    .distinct()
                    .filter(x->a.contains(x))
                    .toArray();
                    
    }
}