class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i = 1 ; i < s.length() ; i += 2)
        {
            char c = s.charAt(i-1);
            int digit = s.charAt(i)-'0';

            char ans = (char)(c+digit);
            str.setCharAt(i,ans);

        }

        return str.toString();
    }
}