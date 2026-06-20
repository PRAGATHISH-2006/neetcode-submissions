class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> a=new ArrayList<>();
        subsets(0,nums,a,new ArrayList<>());
        return a;
    }
    public void subsets(int i,int[] nums,List<List<Integer>> a,List<Integer> t)
    {
        if(i==nums.length)
        {
            a.add(new ArrayList<>(t));
            return;
        }
        t.add(nums[i]);
        subsets(i+1,nums,a,t);
        t.remove(t.size()-1);
        subsets(i+1,nums,a,t);
    }
}