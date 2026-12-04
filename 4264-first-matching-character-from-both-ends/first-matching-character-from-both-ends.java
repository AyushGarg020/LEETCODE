class Solution {
    public int firstMatchingIndex(String s) {
        int left = 0;
        int right = s.length()-1;
        int ans = -1;
        while(left<=right) {
            if(s.charAt(left) == s.charAt(right)) {
                ans = left;
                break;
            }
            right--;
            left++;
        }
        return ans;
    }
}