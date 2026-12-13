class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            char ch = arr[i - 1];
            int shift = arr[i] - '0';
            for (int j = 0; j < shift; j++) {
                ch++;
            }
            arr[i] = ch;
        }
        return new String(arr);
    }
}