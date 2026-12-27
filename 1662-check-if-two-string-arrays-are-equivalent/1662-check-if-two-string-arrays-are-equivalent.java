class Solution {
    public boolean arrayStringsAreEqual(String[] q, String[] w) {
        StringBuilder a=new StringBuilder();
        StringBuilder b=new StringBuilder();

        Arrays.stream(q)
                .map(x->a.append(x))
                .toArray();

        Arrays.stream(w)
                .map(x->b.append(x))
                .toArray();

        System.out.println(a.toString()+" "+b.toString());
        return a.toString().equals(b.toString());
    }
}