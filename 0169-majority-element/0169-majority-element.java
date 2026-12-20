class Solution {
    public int majorityElement(int[] arr) {
        int n=arr.length;

        return Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue()>n/2)
                .mapToInt(x->x.getKey())
                .findFirst()
                .orElse(0);
    }
}