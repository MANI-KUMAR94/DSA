class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
          
         int max = 0;
         HashSet<Character> set = new HashSet<>();
        int l = 0;
         for(int r=0;r<n;r++){
            char ch = s.charAt(r);
            while(set.contains(ch)){
                set.remove(s.charAt(l));
                l++;
            }
            set.add(ch);
            int len = r-l+1;
            max = Math.max(len,max);
         }
         return max;

    }
}