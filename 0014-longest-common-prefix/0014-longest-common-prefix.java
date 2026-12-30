class Solution {
    public String longestCommonPrefix(String[] strs) {

        if(strs.length == 0) return "";

        int j;

        k: for(j = 0; j < strs[0].length(); j++) {

            char ch = strs[0].charAt(j);

            for(int i = 1; i < strs.length; i++) {

                if(j >= strs[i].length() || strs[i].charAt(j) != ch) {
                    break k;
                }
            }
        }

        return strs[0].substring(0, j);
    }
}