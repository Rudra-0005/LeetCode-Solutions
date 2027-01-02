class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max2 = -1;

        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i++) {

            if (Character.isDigit(arr[i])) {

                int num = arr[i] - '0';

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