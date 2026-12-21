class Solution {
    public boolean isAnagram(String s1, String t1) {

        if (s1.length() != t1.length()) {
            return false;
        }

        char[] s = s1.toCharArray();
        char[] t = t1.toCharArray();
        Arrays.sort(s);
        Arrays.sort(t);

        return Arrays.equals(s, t);
    }
}
