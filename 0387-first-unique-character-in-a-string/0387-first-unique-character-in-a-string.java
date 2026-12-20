class Solution {
    public int firstUniqChar(String s) {
        return s.chars()
                .mapToObj(x->(char)x)
                .collect(Collectors.groupingBy(x->x,LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e->e.getValue()==1)
                .map(e->e.getKey())
                .findFirst()
                .map(s::indexOf)
                .orElse(-1);
    }
}
