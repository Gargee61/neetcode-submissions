class Solution {
    Map<Character, List<Character>> map = new HashMap<>();
    List<String> res = new ArrayList<>();

    public Solution() {
        map.put('2', new ArrayList<>(Arrays.asList('a', 'b', 'c')));
        map.put('3', new ArrayList<>(Arrays.asList('d', 'e', 'f')));
        map.put('4', new ArrayList<>(Arrays.asList('g', 'h', 'i')));
        map.put('5', new ArrayList<>(Arrays.asList('j', 'k', 'l')));
        map.put('6', new ArrayList<>(Arrays.asList('m', 'n', 'o')));
        map.put('7', new ArrayList<>(Arrays.asList('p', 'q', 'r', 's')));
        map.put('8', new ArrayList<>(Arrays.asList('t', 'u', 'v')));
        map.put('9', new ArrayList<>(Arrays.asList('w', 'x', 'y', 'z')));
    }
    public List<String> letterCombinations(String digits) {
       backtrack(digits, new StringBuilder(""), 0);
        return res;
    }

    private void backtrack(String digits, StringBuilder curr, int i) {
        if (curr.length() == digits.length()) {
            if (curr.length() > 0) res.add(curr.toString());
            return;
        }
        char digit = digits.charAt(i);
        List<Character> letters = map.get(digit);
        for (char letter : letters) {
            curr.append(letter);
            backtrack(digits, curr, i + 1);
            curr.deleteCharAt(curr.length() - 1);
        }  
    }
}
