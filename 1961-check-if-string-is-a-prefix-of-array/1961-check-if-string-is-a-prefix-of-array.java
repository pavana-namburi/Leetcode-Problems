class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int n=s.length(),m=words.length,i=0;

        while(i<m && sb.length()<=n){
            sb.append(words[i]);
            i++;

            if(sb.toString().equals(s))
                return true;
        }

        return sb.equals(s);
    }
}