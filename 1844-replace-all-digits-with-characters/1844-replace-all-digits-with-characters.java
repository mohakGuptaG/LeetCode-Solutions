class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                sb.append(shift(s.charAt(i-1), s.charAt(i)));
            }
            else{
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }

    public static char shift(char letter , char num){
        return (char)(letter + (num - '0'));
    }
}