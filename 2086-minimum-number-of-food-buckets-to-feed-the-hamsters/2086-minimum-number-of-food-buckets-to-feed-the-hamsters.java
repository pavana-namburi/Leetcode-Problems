class Solution {
    public int minimumBuckets(String h) {
        int n=h.length();
        int cnt=0,lb=-1;
        for(int i=0;i<n;i++){
            if(h.charAt(i)=='H'){
                if((i-1<0 || h.charAt(i-1)!='.') && (i+1>=n || h.charAt(i+1)!='.')){
                    return -1;
                }

                if(lb!=-1 && i-lb==1)
                    continue;
                else{
                    cnt++;
                    if(i+1<n && h.charAt(i+1)=='.')
                        lb=i+1;
                    else
                        lb=i-1;
                }
            }
        }

        return cnt;
    }
}