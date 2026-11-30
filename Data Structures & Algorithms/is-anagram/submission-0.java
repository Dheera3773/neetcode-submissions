class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] scnt = new int[26];
        int[] tcnt = new int[26];

        for (char ch : s.toCharArray()) {
            scnt[Character.toUpperCase(ch) - 'A']++;
        }

        for (char ch : t.toCharArray()) {
            tcnt[Character.toUpperCase(ch) - 'A']++;
        }

        return Arrays.equals(scnt, tcnt);
    }
}
