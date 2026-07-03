class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] charArr = s.toCharArray();
        int l = 0;
        int r = 0;
        int maxCount = 0;
        Map<Character, Integer> map = new HashMap<>();
        while (r < charArr.length) {
            if (!map.containsKey(charArr[r]) || map.get(charArr[r]) < l) {
                map.put(charArr[r], r);
                maxCount = Math.max(maxCount, r - l + 1);
            } else {
                l = map.get(charArr[r]) + 1;
                map.put(charArr[r], r);
            }
            r++;
        }
        return maxCount;
    }
}
