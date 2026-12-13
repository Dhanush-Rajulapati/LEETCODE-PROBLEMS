class Solution {
    public String replaceDigits(String s) {
        StringBuffer res = new StringBuffer();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(Character.isDigit(ch))
            {
                res.append((char)(s.charAt(i-1)+(ch-'0')));
            }
            else
            {
                res.append(ch);
            }
        }
        return res.toString();
    }
}