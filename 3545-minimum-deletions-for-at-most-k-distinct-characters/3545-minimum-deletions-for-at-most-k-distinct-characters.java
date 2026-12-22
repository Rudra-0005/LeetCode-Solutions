class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int distinct = 0;
        int minops = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        for (int i = 0; i < 26 && distinct > k; i++) {
            if (freq[i] > 0) {
                minops += freq[i];
                distinct--;
            }
        }

        return minops;
    }
}