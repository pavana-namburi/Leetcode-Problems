class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }

        for(int x[]:operations){
            int t=hm.get(x[0]);
            nums[t]=x[1];
            hm.remove(x[0]);
            hm.put(x[1],t);
        }

        return nums;
    }
}