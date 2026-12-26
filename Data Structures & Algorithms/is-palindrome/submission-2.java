class Solution {
    boolean invalid(char ch){
        if(('A' <= ch && ch <= 'Z') || ('0' <= ch && ch <= '9')) return false;
        return true;
    }

    public boolean isPalindrome(String s) {
        s = s.toUpperCase();
        int i = 0, j = s.length() - 1;
        while(i < j){
            while(i < j && invalid(s.charAt(i))) i++;
            while(i < j && invalid(s.charAt(j))) j--;
            if(s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }
}
