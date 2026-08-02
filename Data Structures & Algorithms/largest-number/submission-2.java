class Solution {
    public String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(strs, (s1, s2) -> (s2 + s1).compareTo(s1 + s2));

        if (strs[0].equals("0")) {
            return "0";
        }

        StringBuilder a = new StringBuilder();
        for (String s : strs) {
            a.append(s);
        }
        return a.toString();
    }
}