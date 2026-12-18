class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.equals(t)){
            return true;
        }
        char[] s_letters = s.toCharArray();
        char[] t_letters = t.toCharArray();

        Arrays.sort(s_letters);
        Arrays.sort(t_letters);


        if (Arrays.equals(s_letters, t_letters)){
            return true;
        }
        return false;
    }
}
