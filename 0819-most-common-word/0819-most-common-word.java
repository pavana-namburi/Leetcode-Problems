class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> b=new HashSet<>(Arrays.asList(banned));

        return Arrays.stream(paragraph.toLowerCase().split("[^a-zA-Z]+"))
                    .filter(x->!x.isBlank())
                    .filter(x->!b.contains(x))
                    .collect(Collectors.groupingBy(x->x,Collectors.counting()))
                    .entrySet()
                    .stream()
                    .max(Map.Entry.comparingByValue())
                    .map(x->x.getKey())
                    .orElse(" ");
    }
}