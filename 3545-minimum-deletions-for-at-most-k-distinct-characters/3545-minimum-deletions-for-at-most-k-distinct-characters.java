class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length(),j=0,l=0;
        HashMap<Character,Integer> hm=new HashMap<>();

        for(int i=0;i<n;i++){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }

        PriorityQueue<Integer> pq=new PriorityQueue<>(hm.values());
        int unique=pq.size(),remove=0;

        while(unique>k){
            remove+=pq.poll();
            unique--;
        }

        return remove;
    }
}