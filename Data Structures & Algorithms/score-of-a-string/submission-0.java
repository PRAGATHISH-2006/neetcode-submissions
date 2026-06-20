class Solution {
    public int scoreOfString(String s) {
        int sum=0;
        char[] a=s.toCharArray();
        for(int i=1;i<a.length;i++)
        {
            sum+= Math.abs(a[i]-a[i-1]);
        }
        return sum;
    }
}