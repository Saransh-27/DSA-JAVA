class Solution {
    public List<String> letterCombinations(String digits) {
        return phonePad("", digits);
    }

    public List<String> phonePad(String p, String up){
        if(up.isEmpty()){
            List<String> ans = new ArrayList<>();
            ans.add(p);
            return ans;
        }
        String letters = Phone[up.charAt(0)-'0'];
        List<String> ans = new ArrayList<>();
        for (int i = 0; i< letters.length(); i++){
            char ch = letters.charAt(i);
            List<String> take = phonePad(p+ch, up.substring(1));
            ans.addAll(take);
        }
        return ans;
    }

    public String[] Phone = {
            "",     // 0
            "",     // 1
            "abc",  // 2
            "def",  // 3
            "ghi",  // 4
            "jkl",  // 5
            "mno",  // 6
            "pqrs", // 7
            "tuv",  // 8
            "wxyz"  // 9
    };
}