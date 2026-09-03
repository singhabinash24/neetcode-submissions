class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length()) {
            return false;
        }
        int[] s1Count = new int[26];
        int[] s2Count = new int[26];
        for (char ch : s1.toCharArray()) {
            s1Count[ch - 'a']++;
        }
        int matches = 0;
        int l = 0;
        int r = s1.length() - 1;
        for (int i = l; i <= r; i++) {
            s2Count[s2.charAt(i) - 'a']++;
        }
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == s2Count[i]) {
                matches++;
            }
        }
        if (matches == 26) {
            return true;
        }
        r++;
        while (r < s2.length()) {
            int index = s2.charAt(r) - 'a';
            s2Count[index]++;
            if (s1Count[index] == s2Count[index]) {
                matches++;
            } else if (s1Count[index] + 1 == s2Count[index]) {
                matches--;
            }
            index = s2.charAt(l) - 'a';
            s2Count[index]--;
            if (s1Count[index] == s2Count[index]) {
                matches++;
            } else if (s1Count[index] - 1 == s2Count[index]) {
                matches--;
            }
            r++;
            l++;
            if (matches == 26) {
                return true;
            }
        }
        return false;
    }
}
