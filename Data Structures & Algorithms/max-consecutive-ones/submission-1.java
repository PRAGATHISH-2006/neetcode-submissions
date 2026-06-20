class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        List<Integer> l=new ArrayList<>();
        int c=0;
        for(int a:nums)
        {
            if(a==1) c++;
            else
            {
                l.add(c);
                c=0;
            }
        }
        l.add(c);
        int n=0;
        for(int a:l)
        {
            if(a>n) n=a;
        }
        return n;
    }
}