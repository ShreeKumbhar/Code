class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<s.length(); i++){

            char curr = s.charAt(i);

            if(Character.isDigit(curr)){
                int shift = curr - '0';
                char ch = (char)(s.charAt(i-1) + shift);
                sb.append(ch);
            }
            else{
                sb.append(curr);
            }
        }

        return sb.toString();
    }
}