class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int c=0;
        Arrays.sort(g);
        Arrays.sort(s);
        for(int i=0;i<s.length;i++)
        {
            for(int j=0;j<g.length;j++)
            {
                if(g[j]<=s[i] && g[j]!=0) 
                {
                    c++;
                    g[j]=0;
                    break;
                }
            }
        }
        return c;
    }
}