class Solution {
    public boolean isAnagram(String s1, String t1) {

        char[] s = s1.toCharArray();
        char[] t = t1.toCharArray();
        Arrays.sort(s);
        Arrays.sort(t);

        if (Arrays.equals(s, t)) {
            return true;
        }
        else {
            return false;
        }
        
    }
}
