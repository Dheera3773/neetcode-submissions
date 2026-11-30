class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;
        int left = 0;
        Set<Character> unqChar = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            while (!unqChar.add(c)) {
                unqChar.remove(s.charAt(left));
                left++;
            }
            res = Math.max(res, right - left + 1);
        }

        return res;
    }
}