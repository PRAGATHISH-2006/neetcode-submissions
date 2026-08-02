class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int a[]=new int[m+n];
        int ind=0;
        for(int i:nums1)
        {
            if(i==0) continue;
            else a[ind++]=i;
        }
         for(int i:nums2)
        {
            if(i==0) continue;
            else a[ind++]=i;
        }
        Arrays.sort(a);
        int in=0;
        for(int i:a)
        {
            nums1[in++]=i;
        }
    }
}