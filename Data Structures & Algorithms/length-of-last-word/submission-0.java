class Solution {
    public int lengthOfLastWord(String s) {
        s=s.trim();
        int n=s.length();
        int a=s.lastIndexOf(" ");
        return n-a-1;
    }
}