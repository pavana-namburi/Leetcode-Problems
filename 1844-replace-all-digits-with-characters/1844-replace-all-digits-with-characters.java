class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();

        for(int i=0;i<n;i++){
            if(Character.isDigit(s.charAt(i))){
                sb.append((char)(s.charAt(i-1)+(s.charAt(i)-'0')));
            }
            else
                sb.append(s.charAt(i));
        }

        return sb.toString();
    }
}