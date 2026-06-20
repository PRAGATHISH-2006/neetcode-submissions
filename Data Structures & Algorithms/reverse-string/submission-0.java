class Solution {
    public void reverseString(char[] s) {
        char c[]=new char[s.length];
        int ind=0;
        for(int i=s.length-1;i>=0;i--)
        {
            c[ind]=s[i];
            ind++;
        }
        for(int i=0;i<s.length;i++)
        {
            s[i] = c[i];
        }
    }
}