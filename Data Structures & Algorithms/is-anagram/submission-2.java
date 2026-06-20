class Solution {
    public boolean isAnagram(String s, String t) {
       int a[]=new int[26];
       if(s.length()!=t.length()) return false;
       for(char b:s.toCharArray())
       {
            a[b-'a']++;
       }
       for(char b:t.toCharArray())
       {
             a[b-'a']--;
       }
       for(int i=0;i<t.length();i++)
       {
         if(a[t.charAt(i)-'a']!=0) return false;
       }
       return true;
    }
}
