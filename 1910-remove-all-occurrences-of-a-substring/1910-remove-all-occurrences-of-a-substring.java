class Solution {
    public String removeOccurrences(String s, String part){
        if(s.length()<part.length()){
            return s;
        }
        String temp = "";
        for (int i = 0; i < s.length(); i++) {
            if(s.charAt(i) == part.charAt(0) && (i+part.length())<=s.length()){
                temp = temp.concat(s.substring(i,i+part.length()));
            }
            if(temp.equals(part)){
                String first = s.substring(0,i);
                String second = s.substring(i+part.length());
                String result = removeOccurrences(first + second, part);
                return result;
            } else temp = "";
        }
        return s;
    }
}