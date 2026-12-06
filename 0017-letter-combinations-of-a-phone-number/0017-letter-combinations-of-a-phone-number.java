import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }

        String[] mapping = {
            "",     "",     "abc", "def",
            "ghi",  "jkl",  "mno",
            "pqrs", "tuv",  "wxyz"
        };

        backtrack(digits, 0, new StringBuilder(), result, mapping);
        return result;
    }

    void backtrack(String digits, int index, StringBuilder path,
                           List<String> result, String[] mapping) {

        if (index == digits.length()) {
            result.add(path.toString());
            return;
        }

        String letters = mapping[digits.charAt(index) - '0'];

        for (char c : letters.toCharArray()) {
            path.append(c);
            backtrack(digits, index + 1, path, result, mapping);
            path.deleteCharAt(path.length() - 1); // backtrack
        }
    }
}
