class Solution {
    public int[] replaceElements(int[] a) {
        for(int i=0;i<a.length;i++)
        {
            int max=0;
            for(int j=i+1;j<a.length;j++)
            {
                if(a[j]>max) max=a[j];
            }
            a[i]=max;
        }
        a[a.length-1]=-1;
        return a;
    }
}