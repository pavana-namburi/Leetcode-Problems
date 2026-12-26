class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        Map<Integer,Long> a=b.stream()
                                .collect(Collectors.groupingBy(x->x,Collectors.counting()));
        
        return a.keySet()
                .stream()
                .filter(x->a.get(x)%2!=0)
                .sorted()
                .toList();
    }
}