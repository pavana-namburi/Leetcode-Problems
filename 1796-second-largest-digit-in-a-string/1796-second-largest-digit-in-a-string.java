class Solution {
    public int secondHighest(String s) {
        List<Character> al=s.chars()
                .filter(Character::isDigit)
                .mapToObj(x->(char)x)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .limit(2)
                .toList();

        return al.size()==2?al.get(1)-'0':-1;
    }
}