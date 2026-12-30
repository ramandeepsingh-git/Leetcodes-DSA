class Solution {
    public String removeOccurrences(String s, String part){
        if(s.length()>=part.length()){
            String temp = "";
            for (int i = 0; i < s.length(); i++) {
                if(s.charAt(i) == part.charAt(0) && (i+part.length())<=s.length()){
                    temp = temp.concat(s.substring(i,i+part.length()));
                }
                if(temp.equals(part)){
                    return removeOccurrences(s.substring(0,i) + s.substring(i+part.length()), part);
                } else temp = "";
            }
        }
        return s;
    }
}