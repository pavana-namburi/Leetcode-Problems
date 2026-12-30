class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> hm=Arrays.stream(arr)
                                .collect(Collectors.groupingBy(x->x,LinkedHashMap::new,Collectors.counting()))
                                .entrySet()
                                .stream()
                                .filter(x->x.getValue()==1)
                                .map(x->x.getKey())
                                .limit(k)
                                .toList();
        return hm.size()==k?hm.get(k-1):"";
    }
}