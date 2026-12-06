class Solution {
    public String reverseVowels(String s) {
        char[] data = s.toCharArray();
        int start = 0;
        int end = data.length - 1;

        while (start < end) {
            char leftChar = data[start];
            if (!(leftChar == 'a' || leftChar == 'e' || leftChar == 'i' || leftChar == 'o' || leftChar == 'u' ||
                  leftChar == 'A' || leftChar == 'E' || leftChar == 'I' || leftChar == 'O' || leftChar == 'U')) {
                start++;
                continue;
            }

            char rightChar = data[end];
            if (!(rightChar == 'a' || rightChar == 'e' || rightChar == 'i' || rightChar == 'o' || rightChar == 'u' ||
                  rightChar == 'A' || rightChar == 'E' || rightChar == 'I' || rightChar == 'O' || rightChar == 'U')) {
                end--;
                continue;
            }

            char temp = data[start];
            data[start] = data[end];
            data[end] = temp;

            start++;
            end--;
        }

        return new String(data);
    }
}
