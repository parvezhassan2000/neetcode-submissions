class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int[]freq=new int[26];
        for(int i=0;i<s.length();i++){
            if(Character.isLowerCase(s.charAt(i))){
                freq[s.charAt(i)-'a']++;
            }

        }
        int freq1[]=new int[26];
        for(int i=0;i<t.length();i++){
            if(Character.isLowerCase(t.charAt(i))){
                freq1[t.charAt(i)-'a']++;
            }
        }
        for(int i=0;i<26;i++){
            if(freq[i]!=freq1[i]){
                return false;
            }
        }
        return true;
    }
}
