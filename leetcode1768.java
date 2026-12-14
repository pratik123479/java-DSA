class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0;
        int j=0;
        String k="";
        while(i<word1.length() && j<word2.length()){
            k=k+word1.charAt(i);
            k=k+word2.charAt(j);
            i++;
            j++;
        }
        while(i<word1.length() ){
            k=k+word1.charAt(i);
            i++;
        }
        while(j<word2.length()){
            k=k+word2.charAt(j);
            j++;
        }
        return k;
    }
}
