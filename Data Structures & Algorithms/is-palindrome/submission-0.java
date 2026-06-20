class Solution {
    public boolean isPalindrome(String s) {
        String a=s.toLowerCase().replaceAll("[^a-z0-9]","");
        StringBuilder b=new StringBuilder(a).reverse();
        if(a.equals(b.toString())) return true;
        return false;
    }
}
