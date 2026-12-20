import java.util.stream.IntStream;

class Solution {
    public int[] sortArrayByParity(int[] n) {
        return IntStream.concat(
                    Arrays.stream(n)
                    .filter(x->x%2==0) , 
                    Arrays.stream(n)
                    .filter(x->x%2!=0))
                    .toArray();

    }
}