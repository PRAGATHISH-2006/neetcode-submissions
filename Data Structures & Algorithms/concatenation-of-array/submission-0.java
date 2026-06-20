class Solution {
    public int[] getConcatenation(int[] nums) {
        int a[]=new int[nums.length*2];
        int ind=0;
        for(int i=0;i<2;i++)
        {
            for(int b:nums)
            {
              a[ind]+=b;
              ind++;
            }
        }
        return a;
    }
}