class Solution {
    public int lengthOfLongestSubstring(String s) {
        int st=0;
        int e=0;
        int max=0;
        HashSet<Character> a=new HashSet<>();
        while(e<s.length())
        {
            while(a.contains(s.charAt(e)))
            {
                a.remove(s.charAt(st));
                st++;
            }
            a.add(s.charAt(e));
            int w=e-st+1;
            max=Math.max(max,w);
            e++;
        }
        return max;
    }
}