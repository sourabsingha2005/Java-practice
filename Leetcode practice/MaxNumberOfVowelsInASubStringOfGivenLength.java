class Solution {
    public int maxVowels(String s, int k) {

        String vowels = "aeiou";
        int vowelcount = 0;

        for (int i = 0; i < k; i++) {
            if (vowels.indexOf(s.charAt(i)) != -1) {
                vowelcount++;
            }
        }
        int maxVowels = vowelcount;

        for (int i = k; i < s.length(); i++) {
            if (vowels.indexOf(s.charAt(i - k)) != -1) {
                vowelcount--;
            }
            if (vowels.indexOf(s.charAt(i)) != -1) {
                vowelcount++;
            }
            maxVowels = Math.max(maxVowels, vowelcount);
        }
        return maxVowels;
    }
}