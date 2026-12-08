class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long sum=0;
        for (int x : nums) {
            sum += x;
        }

        int res=0;
        long cs=0,min=Long.MAX_VALUE;

        for(int i=0;i<n;i++){
            cs+=nums[i];
            sum-=nums[i];

            long a=cs/(i+1);
            long b;
            if(i==n-1)
                b=0;
            else
                b=sum/(n-i-1);

            long t=Math.abs(a-b);
            if(min>t){
                min=t;
                res=i;
            }
        }

        return res;
    }
}