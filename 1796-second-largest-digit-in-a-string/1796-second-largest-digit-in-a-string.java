class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max2 = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                int num = ch - '0';

                if (num > max) {
                    max2 = max;
                    max = num;
                }
                else if (num < max && num > max2) {
                    max2 = num;
                }
            }
        }

        return max2;
    }
}