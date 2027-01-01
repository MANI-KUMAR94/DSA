class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int vowel = 0;
        int max=0;
        int l = 0;
        for(int r=0;r<n;r++){
            if(isVowel(s.charAt(r))){
                vowel++;
            }
            if(r-l+1 == k){
                max = Math.max(vowel,max);
                if(isVowel(s.charAt(l))){
                    vowel--;
                }
                l++;
            }
             
        }
        return max;
    }
    static boolean isVowel(char ch){
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch ==  'u';
    }
}