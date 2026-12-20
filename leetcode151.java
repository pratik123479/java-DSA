class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        String k="";
        for (int i=0; i<words.length;i++){
            k=k+words[words.length-1-i];
            if(i!=words.length-1){
                k=k+" ";
            }
        }
        return k;
    }
}
